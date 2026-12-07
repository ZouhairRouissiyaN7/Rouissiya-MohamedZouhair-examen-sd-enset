package rouissiya.zouhair.beneficiary_service.query.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import rouissiya.zouhair.beneficiary_service.query.entities.Beneficiary;

public interface BeneficiaryRepository extends JpaRepository<Beneficiary, String> {
}
