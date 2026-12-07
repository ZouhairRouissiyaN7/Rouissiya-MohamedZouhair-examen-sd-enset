package rouissiya.zouhair.common_api.events;

import rouissiya.zouhair.common_api.enums.VirementEtat;
import rouissiya.zouhair.common_api.enums.VirementType;

import java.time.LocalDate;

public record VirementCreatedEvent(
        String virementId,
        String beneficiaryId,
        String ribCompteDebite,
        double montant,
        String description,
        LocalDate date,
        VirementType type,
        VirementEtat etat) {
}
