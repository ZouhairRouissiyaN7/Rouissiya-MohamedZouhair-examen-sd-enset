package rouissiya.zouhair.beneficiary_service.query.handlers;

import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;
import rouissiya.zouhair.beneficiary_service.query.entities.Beneficiary;
import rouissiya.zouhair.beneficiary_service.query.queries.GetAllBeneficiariesQuery;
import rouissiya.zouhair.beneficiary_service.query.repositories.BeneficiaryRepository;
import rouissiya.zouhair.common_api.dtos.BeneficiaryDTO;
import rouissiya.zouhair.common_api.queries.GetBeneficiaryByIdQuery;

@Component
public class BeneficiaryQueryHandler {

    private final BeneficiaryRepository beneficiaryRepository;

    public BeneficiaryQueryHandler(BeneficiaryRepository beneficiaryRepository) {
        this.beneficiaryRepository = beneficiaryRepository;
    }

    @QueryHandler
    public Beneficiary[] handle(GetAllBeneficiariesQuery query) {
        return beneficiaryRepository.findAll().toArray(new Beneficiary[0]);
    }

    @QueryHandler
    public BeneficiaryDTO handle(GetBeneficiaryByIdQuery query) {
        Beneficiary b = beneficiaryRepository.findById(query.beneficiaryId())
                .orElseThrow(() -> new RuntimeException("Beneficiaire introuvable: " + query.beneficiaryId()));
        return new BeneficiaryDTO(b.getId(), b.getNom(), b.getPrenom(), b.getRib(), b.getType());
    }
}
