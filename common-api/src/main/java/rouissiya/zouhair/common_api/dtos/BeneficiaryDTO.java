package rouissiya.zouhair.common_api.dtos;

import rouissiya.zouhair.common_api.enums.BeneficiaryType;

public record BeneficiaryDTO(
        String id,
        String nom,
        String prenom,
        String rib,
        BeneficiaryType type) {
}
