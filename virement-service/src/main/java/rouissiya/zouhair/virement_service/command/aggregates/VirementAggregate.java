package rouissiya.zouhair.virement_service.command.aggregates;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import rouissiya.zouhair.common_api.enums.VirementEtat;
import rouissiya.zouhair.common_api.enums.VirementType;
import rouissiya.zouhair.common_api.events.VirementCreatedEvent;
import rouissiya.zouhair.common_api.events.VirementEtatChangedEvent;
import rouissiya.zouhair.virement_service.command.commands.ChangeVirementEtatCommand;
import rouissiya.zouhair.virement_service.command.commands.CreateVirementCommand;

import java.time.LocalDate;
import java.util.Map;
import java.util.Set;

@Aggregate
@Slf4j
public class VirementAggregate {

    private static final Map<VirementEtat, Set<VirementEtat>> ALLOWED_TRANSITIONS = Map.of(
            VirementEtat.PENDING, Set.of(VirementEtat.EXECUTED, VirementEtat.REJECTED, VirementEtat.CANCELED),
            VirementEtat.EXECUTED, Set.of(),
            VirementEtat.REJECTED, Set.of(),
            VirementEtat.CANCELED, Set.of()
    );

    @AggregateIdentifier
    private String virementId;
    private String beneficiaryId;
    private String ribCompteDebite;
    private double montant;
    private String description;
    private LocalDate date;
    private VirementType type;
    private VirementEtat etat;

    protected VirementAggregate() {
    }

    @CommandHandler
    public VirementAggregate(CreateVirementCommand command) {
        log.info("CreateVirementCommand received");
        if (command.montant() <= 100) {
            throw new IllegalArgumentException("Le montant doit etre superieur a 100 DH");
        }
        if (command.beneficiaryId() == null || command.beneficiaryId().isBlank()) {
            throw new IllegalArgumentException("L'identifiant du beneficiaire est obligatoire");
        }
        if (command.ribCompteDebite() == null || command.ribCompteDebite().isBlank()) {
            throw new IllegalArgumentException("Le RIB du compte debite est obligatoire");
        }
        checkBalance(command.ribCompteDebite(), command.montant());
        AggregateLifecycle.apply(new VirementCreatedEvent(
                command.id(), command.beneficiaryId(), command.ribCompteDebite(),
                command.montant(), command.description(), command.date(),
                command.type(), VirementEtat.PENDING));
    }

    @EventSourcingHandler
    public void on(VirementCreatedEvent event) {
        log.info("VirementCreatedEvent occurred");
        this.virementId = event.virementId();
        this.beneficiaryId = event.beneficiaryId();
        this.ribCompteDebite = event.ribCompteDebite();
        this.montant = event.montant();
        this.description = event.description();
        this.date = event.date();
        this.type = event.type();
        this.etat = event.etat();
    }

    @CommandHandler
    public void handle(ChangeVirementEtatCommand command) {
        log.info("ChangeVirementEtatCommand received");
        Set<VirementEtat> allowed = ALLOWED_TRANSITIONS.getOrDefault(this.etat, Set.of());
        if (!allowed.contains(command.etat())) {
            throw new IllegalStateException("Transition non autorisee de " + this.etat + " vers " + command.etat());
        }
        AggregateLifecycle.apply(new VirementEtatChangedEvent(command.id(), command.etat()));
    }

    @EventSourcingHandler
    public void on(VirementEtatChangedEvent event) {
        log.info("VirementEtatChangedEvent occurred");
        this.etat = event.etat();
    }

    private void checkBalance(String rib, double montant) {
        log.info("Verification du solde pour RIB {} montant {}", rib, montant);
    }
}
