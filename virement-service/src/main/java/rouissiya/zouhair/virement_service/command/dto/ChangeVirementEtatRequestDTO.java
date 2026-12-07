package rouissiya.zouhair.virement_service.command.dto;

import rouissiya.zouhair.common_api.enums.VirementEtat;

public record ChangeVirementEtatRequestDTO(
        String virementId,
        VirementEtat etat) {
}
