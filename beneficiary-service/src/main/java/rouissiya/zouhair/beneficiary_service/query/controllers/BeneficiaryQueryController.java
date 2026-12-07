package rouissiya.zouhair.beneficiary_service.query.controllers;

import java.util.concurrent.CompletableFuture;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import rouissiya.zouhair.beneficiary_service.query.entities.Beneficiary;
import rouissiya.zouhair.beneficiary_service.query.queries.GetAllBeneficiariesQuery;
import rouissiya.zouhair.common_api.dtos.BeneficiaryDTO;
import rouissiya.zouhair.common_api.queries.GetBeneficiaryByIdQuery;

@RestController
@RequestMapping("/query/beneficiaries")
@PreAuthorize("hasAnyAuthority('USER','ADMIN')")
public class BeneficiaryQueryController {

    private final QueryGateway queryGateway;

    public BeneficiaryQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/all")
    public CompletableFuture<Beneficiary[]> allBeneficiaries() {
        return queryGateway.query(new GetAllBeneficiariesQuery(), ResponseTypes.instanceOf(Beneficiary[].class));
    }

    @GetMapping("/{beneficiaryId}")
    public CompletableFuture<BeneficiaryDTO> beneficiaryById(@PathVariable String beneficiaryId) {
        return queryGateway.query(new GetBeneficiaryByIdQuery(beneficiaryId), ResponseTypes.instanceOf(BeneficiaryDTO.class));
    }
}
