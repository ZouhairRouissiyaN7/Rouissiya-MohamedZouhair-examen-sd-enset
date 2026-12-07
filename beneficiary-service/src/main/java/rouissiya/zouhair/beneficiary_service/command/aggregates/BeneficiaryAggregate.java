package rouissiya.zouhair.beneficiary_service.command.aggregates;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import rouissiya.zouhair.beneficiary_service.command.commands.CreateBeneficiaryCommand;
import rouissiya.zouhair.beneficiary_service.command.commands.UpdateBeneficiaryCommand;
import rouissiya.zouhair.common_api.enums.BeneficiaryType;
import rouissiya.zouhair.common_api.events.BeneficiaryCreatedEvent;
import rouissiya.zouhair.common_api.events.BeneficiaryUpdatedEvent;

@Aggregate
@Slf4j
public class BeneficiaryAggregate {

    @AggregateIdentifier
    private String beneficiaryId;
    private String nom;
    private String prenom;
    private String rib;
    private BeneficiaryType type;

    protected BeneficiaryAggregate() {
    }

    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand command) {
        log.info("CreateBeneficiaryCommand received");
        validateRib(command.rib());
        validate(command.nom(), command.prenom());
        AggregateLifecycle.apply(new BeneficiaryCreatedEvent(
                command.id(), command.nom(), command.prenom(), command.rib(), command.type()));
    }

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {
        log.info("BeneficiaryCreatedEvent occurred");
        this.beneficiaryId = event.beneficiaryId();
        this.nom = event.nom();
        this.prenom = event.prenom();
        this.rib = event.rib();
        this.type = event.type();
    }

    @CommandHandler
    public void handle(UpdateBeneficiaryCommand command) {
        log.info("UpdateBeneficiaryCommand received");
        validateRib(command.rib());
        validate(command.nom(), command.prenom());
        AggregateLifecycle.apply(new BeneficiaryUpdatedEvent(
                command.id(), command.nom(), command.prenom(), command.rib(), command.type()));
    }

    @EventSourcingHandler
    public void on(BeneficiaryUpdatedEvent event) {
        log.info("BeneficiaryUpdatedEvent occurred");
        this.nom = event.nom();
        this.prenom = event.prenom();
        this.rib = event.rib();
        this.type = event.type();
    }

    private void validateRib(String rib) {
        if (rib == null || rib.isBlank()) {
            throw new IllegalArgumentException("Le RIB est obligatoire");
        }
        if (rib.length() != 24) {
            throw new IllegalArgumentException("Le RIB doit contenir exactement 24 caracteres");
        }
    }

    private void validate(String nom, String prenom) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom est obligatoire");
        }
        if (prenom == null || prenom.isBlank()) {
            throw new IllegalArgumentException("Le prenom est obligatoire");
        }
    }
}
