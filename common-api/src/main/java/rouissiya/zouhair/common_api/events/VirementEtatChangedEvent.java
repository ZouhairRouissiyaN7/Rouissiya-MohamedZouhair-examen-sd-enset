package rouissiya.zouhair.common_api.events;

import rouissiya.zouhair.common_api.enums.VirementEtat;

public record VirementEtatChangedEvent(
        String virementId,
        VirementEtat etat) {
}
