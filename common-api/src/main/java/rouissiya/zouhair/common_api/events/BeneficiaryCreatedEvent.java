package rouissiya.zouhair.common_api.events;

import rouissiya.zouhair.common_api.enums.BeneficiaryType;

public record BeneficiaryCreatedEvent(
        String beneficiaryId,
        String nom,
        String prenom,
        String rib,
        BeneficiaryType type) {
}
