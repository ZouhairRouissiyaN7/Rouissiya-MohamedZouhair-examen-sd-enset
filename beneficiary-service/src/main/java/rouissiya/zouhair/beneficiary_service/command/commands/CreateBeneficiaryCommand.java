package rouissiya.zouhair.beneficiary_service.command.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;
import rouissiya.zouhair.common_api.enums.BeneficiaryType;

public record CreateBeneficiaryCommand(
        @TargetAggregateIdentifier String id,
        String nom,
        String prenom,
        String rib,
        BeneficiaryType type) {
}
