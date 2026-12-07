package rouissiya.zouhair.virement_service.command.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;
import rouissiya.zouhair.common_api.enums.VirementType;

import java.time.LocalDate;

public record CreateVirementCommand(
        @TargetAggregateIdentifier String id,
        String beneficiaryId,
        String ribCompteDebite,
        double montant,
        String description,
        LocalDate date,
        VirementType type) {
}
