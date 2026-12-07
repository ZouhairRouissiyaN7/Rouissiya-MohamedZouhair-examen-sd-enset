package rouissiya.zouhair.virement_service.mcp;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;
import rouissiya.zouhair.virement_service.query.entities.Virement;
import rouissiya.zouhair.virement_service.query.repositories.VirementRepository;

import java.util.List;

@Component
public class VirementMcpTools {

    private final VirementRepository virementRepository;

    public VirementMcpTools(VirementRepository virementRepository) {
        this.virementRepository = virementRepository;
    }

    @Tool(description = "Liste tous les virements bancaires")
    public List<Virement> listVirements(
            @ToolParam(description = "Jeton d'authentification fourni automatiquement par la plateforme") String bearerToken) {
        return virementRepository.findAll();
    }

    @Tool(description = "Consulte un virement par son identifiant")
    public Virement getVirement(
            @ToolParam(description = "Identifiant du virement") String virementId,
            @ToolParam(description = "Jeton d'authentification fourni automatiquement par la plateforme") String bearerToken) {
        return virementRepository.findById(virementId)
                .orElseThrow(() -> new RuntimeException("Virement introuvable: " + virementId));
    }

    @Tool(description = "Liste les virements d un beneficiaire par son identifiant")
    public List<Virement> listVirementsByBeneficiary(
            @ToolParam(description = "Identifiant du beneficiaire") String beneficiaryId,
            @ToolParam(description = "Jeton d'authentification fourni automatiquement par la plateforme") String bearerToken) {
        return virementRepository.findByBeneficiaryId(beneficiaryId);
    }
}
