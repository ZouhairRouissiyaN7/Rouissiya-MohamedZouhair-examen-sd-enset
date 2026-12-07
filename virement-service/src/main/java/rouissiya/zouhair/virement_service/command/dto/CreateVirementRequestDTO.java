package rouissiya.zouhair.virement_service.command.dto;

import rouissiya.zouhair.common_api.enums.VirementType;

import java.time.LocalDate;

public record CreateVirementRequestDTO(
        String beneficiaryId,
        String ribCompteDebite,
        double montant,
        String description,
        LocalDate date,
        VirementType type) {
}
