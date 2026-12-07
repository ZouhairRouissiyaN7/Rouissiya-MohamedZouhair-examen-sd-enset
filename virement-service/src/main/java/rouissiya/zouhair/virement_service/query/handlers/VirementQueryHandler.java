package rouissiya.zouhair.virement_service.query.handlers;

import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;
import rouissiya.zouhair.common_api.queries.GetVirementByIdQuery;
import rouissiya.zouhair.virement_service.query.entities.Virement;
import rouissiya.zouhair.virement_service.query.queries.GetAllVirementsQuery;
import rouissiya.zouhair.virement_service.query.queries.GetVirementsByBeneficiaryQuery;
import rouissiya.zouhair.virement_service.query.queries.WatchVirementQuery;
import rouissiya.zouhair.virement_service.query.repositories.VirementRepository;

@Component
public class VirementQueryHandler {

    private final VirementRepository virementRepository;

    public VirementQueryHandler(VirementRepository virementRepository) {
        this.virementRepository = virementRepository;
    }

    @QueryHandler
    public Virement[] handle(GetAllVirementsQuery query) {
        return virementRepository.findAll().toArray(Virement[]::new);
    }

    @QueryHandler
    public Virement handle(GetVirementByIdQuery query) {
        return virementRepository.findById(query.virementId())
                .orElseThrow(() -> new RuntimeException("Virement introuvable: " + query.virementId()));
    }

    @QueryHandler
    public Virement[] handle(GetVirementsByBeneficiaryQuery query) {
        return virementRepository.findByBeneficiaryId(query.beneficiaryId()).toArray(Virement[]::new);
    }

    @QueryHandler
    public Virement handle(WatchVirementQuery query) {
        return new Virement();
    }
}
