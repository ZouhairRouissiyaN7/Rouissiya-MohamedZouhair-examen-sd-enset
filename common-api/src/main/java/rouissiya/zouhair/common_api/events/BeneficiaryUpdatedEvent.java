package rouissiya.zouhair.common_api.events;

import rouissiya.zouhair.common_api.enums.BeneficiaryType;

public record BeneficiaryUpdatedEvent(
        String beneficiaryId,
        String nom,
        String prenom,
        String rib,
        BeneficiaryType type) {
}
