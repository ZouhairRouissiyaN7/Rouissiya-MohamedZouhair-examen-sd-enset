package rouissiya.zouhair.virement_service.query.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import rouissiya.zouhair.virement_service.query.entities.Virement;

import java.util.List;

public interface VirementRepository extends JpaRepository<Virement, String> {
    List<Virement> findByBeneficiaryId(String beneficiaryId);
}
