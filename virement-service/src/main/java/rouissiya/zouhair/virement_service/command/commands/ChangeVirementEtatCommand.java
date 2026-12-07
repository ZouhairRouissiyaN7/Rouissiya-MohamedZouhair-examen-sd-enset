package rouissiya.zouhair.virement_service.command.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;
import rouissiya.zouhair.common_api.enums.VirementEtat;

public record ChangeVirementEtatCommand(
        @TargetAggregateIdentifier String id,
        VirementEtat etat) {
}
