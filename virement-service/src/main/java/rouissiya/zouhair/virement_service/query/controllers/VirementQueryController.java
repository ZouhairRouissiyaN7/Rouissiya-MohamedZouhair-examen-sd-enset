package rouissiya.zouhair.virement_service.query.controllers;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.axonframework.queryhandling.SubscriptionQueryResult;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import rouissiya.zouhair.common_api.queries.GetVirementByIdQuery;
import rouissiya.zouhair.virement_service.query.entities.Virement;
import rouissiya.zouhair.virement_service.query.queries.GetAllVirementsQuery;
import rouissiya.zouhair.virement_service.query.queries.GetVirementsByBeneficiaryQuery;
import rouissiya.zouhair.virement_service.query.queries.WatchVirementQuery;


import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/virements")
@PreAuthorize("hasAnyAuthority('USER','ADMIN')")
public class VirementQueryController {

    private final QueryGateway queryGateway;

    public VirementQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/all")
    public CompletableFuture<Virement[]> allVirements() {
        return queryGateway.query(new GetAllVirementsQuery(), ResponseTypes.instanceOf(Virement[].class));
    }

    @GetMapping("/{virementId}")
    public CompletableFuture<Virement> virementById(@PathVariable String virementId) {
        return queryGateway.query(new GetVirementByIdQuery(virementId), ResponseTypes.instanceOf(Virement.class));
    }

    @GetMapping("/beneficiary/{beneficiaryId}")
    public CompletableFuture<Virement[]> virementsByBeneficiary(@PathVariable String beneficiaryId) {
        return queryGateway.query(new GetVirementsByBeneficiaryQuery(beneficiaryId), ResponseTypes.instanceOf(Virement[].class));
    }

    @GetMapping(value = "/watch/{virementId}", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Virement> watchVirement(@PathVariable String virementId) {
        SubscriptionQueryResult<Virement, Virement> result = queryGateway.subscriptionQuery(
                new WatchVirementQuery(virementId),
                ResponseTypes.instanceOf(Virement.class),
                ResponseTypes.instanceOf(Virement.class));
        return result.initialResult()
                .filter(v -> v.getId() != null)
                .concatWith(result.updates())
                .doFinally(signal -> result.close());
    }
}
