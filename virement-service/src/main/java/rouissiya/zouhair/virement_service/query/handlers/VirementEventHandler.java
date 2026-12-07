package rouissiya.zouhair.virement_service.query.handlers;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Service;
import rouissiya.zouhair.common_api.events.VirementCreatedEvent;
import rouissiya.zouhair.common_api.events.VirementEtatChangedEvent;
import rouissiya.zouhair.virement_service.query.entities.Virement;
import rouissiya.zouhair.virement_service.query.queries.WatchVirementQuery;
import rouissiya.zouhair.virement_service.query.repositories.VirementRepository;

@Service
@Slf4j
public class VirementEventHandler {

    private final VirementRepository virementRepository;
    private final QueryUpdateEmitter queryUpdateEmitter;

    public VirementEventHandler(VirementRepository virementRepository, QueryUpdateEmitter queryUpdateEmitter) {
        this.virementRepository = virementRepository;
        this.queryUpdateEmitter = queryUpdateEmitter;
    }

    @EventHandler
    public void on(VirementCreatedEvent event) {
        log.info("QUERY SIDE: VirementCreatedEvent received");
        Virement virement = Virement.builder()
                .id(event.virementId())
                .beneficiaryId(event.beneficiaryId())
                .ribCompteDebite(event.ribCompteDebite())
                .montant(event.montant())
                .description(event.description())
                .date(event.date())
                .type(event.type())
                .etat(event.etat())
                .build();
        virementRepository.save(virement);
        queryUpdateEmitter.emit(WatchVirementQuery.class,
                q -> q.virementId().equals(event.virementId()), virement);
    }

    @EventHandler
    public void on(VirementEtatChangedEvent event) {
        log.info("QUERY SIDE: VirementEtatChangedEvent received");
        Virement virement = virementRepository.findById(event.virementId()).orElseThrow();
        virement.setEtat(event.etat());
        virementRepository.save(virement);
        queryUpdateEmitter.emit(WatchVirementQuery.class,
                q -> q.virementId().equals(event.virementId()), virement);
    }
}
