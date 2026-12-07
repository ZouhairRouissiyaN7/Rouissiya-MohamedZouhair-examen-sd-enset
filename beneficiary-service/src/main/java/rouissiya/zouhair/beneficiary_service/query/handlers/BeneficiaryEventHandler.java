package rouissiya.zouhair.beneficiary_service.query.handlers;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;
import rouissiya.zouhair.beneficiary_service.query.entities.Beneficiary;
import rouissiya.zouhair.beneficiary_service.query.repositories.BeneficiaryRepository;
import rouissiya.zouhair.common_api.events.BeneficiaryCreatedEvent;
import rouissiya.zouhair.common_api.events.BeneficiaryUpdatedEvent;

@Service
@Slf4j
public class BeneficiaryEventHandler {

    private final BeneficiaryRepository beneficiaryRepository;

    public BeneficiaryEventHandler(BeneficiaryRepository beneficiaryRepository) {
        this.beneficiaryRepository = beneficiaryRepository;
    }

    @EventHandler
    public void on(BeneficiaryCreatedEvent event) {
        log.info("QUERY SIDE: BeneficiaryCreatedEvent received");
        beneficiaryRepository.save(Beneficiary.builder()
                .id(event.beneficiaryId())
                .nom(event.nom())
                .prenom(event.prenom())
                .rib(event.rib())
                .type(event.type())
                .build());
    }

    @EventHandler
    public void on(BeneficiaryUpdatedEvent event) {
        log.info("QUERY SIDE: BeneficiaryUpdatedEvent received");
        Beneficiary beneficiary = beneficiaryRepository.findById(event.beneficiaryId()).orElseThrow();
        beneficiary.setNom(event.nom());
        beneficiary.setPrenom(event.prenom());
        beneficiary.setRib(event.rib());
        beneficiary.setType(event.type());
        beneficiaryRepository.save(beneficiary);
    }
}
