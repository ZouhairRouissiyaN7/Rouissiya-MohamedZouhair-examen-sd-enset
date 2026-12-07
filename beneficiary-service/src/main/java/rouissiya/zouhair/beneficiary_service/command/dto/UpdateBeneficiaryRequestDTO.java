package rouissiya.zouhair.beneficiary_service.command.dto;

import rouissiya.zouhair.common_api.enums.BeneficiaryType;

public record UpdateBeneficiaryRequestDTO(
        String beneficiaryId,
        String nom,
        String prenom,
        String rib,
        BeneficiaryType type) {
}
