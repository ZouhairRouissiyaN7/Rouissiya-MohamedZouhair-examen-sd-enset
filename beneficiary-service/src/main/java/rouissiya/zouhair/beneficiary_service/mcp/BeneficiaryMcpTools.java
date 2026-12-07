package rouissiya.zouhair.beneficiary_service.mcp;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;
import rouissiya.zouhair.beneficiary_service.query.entities.Beneficiary;
import rouissiya.zouhair.beneficiary_service.query.repositories.BeneficiaryRepository;

import java.util.List;

@Component
public class BeneficiaryMcpTools {

    private final BeneficiaryRepository beneficiaryRepository;

    public BeneficiaryMcpTools(BeneficiaryRepository beneficiaryRepository) {
        this.beneficiaryRepository = beneficiaryRepository;
    }

    @Tool(description = "Liste tous les beneficiaires de la banque")
    public List<Beneficiary> listBeneficiaries(
            @ToolParam(description = "Jeton d'authentification fourni automatiquement par la plateforme") String bearerToken) {
        return beneficiaryRepository.findAll();
    }

    @Tool(description = "Consulte un beneficiaire par son identifiant")
    public Beneficiary getBeneficiary(
            @ToolParam(description = "Identifiant du beneficiaire") String beneficiaryId,
            @ToolParam(description = "Jeton d'authentification fourni automatiquement par la plateforme") String bearerToken) {
        return beneficiaryRepository.findById(beneficiaryId)
                .orElseThrow(() -> new RuntimeException("Beneficiaire introuvable: " + beneficiaryId));
    }
}
