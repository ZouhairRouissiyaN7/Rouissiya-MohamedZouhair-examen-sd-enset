package rouissiya.zouhair.beneficiary_service.command.controllers;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import rouissiya.zouhair.beneficiary_service.command.commands.CreateBeneficiaryCommand;
import rouissiya.zouhair.beneficiary_service.command.commands.UpdateBeneficiaryCommand;
import rouissiya.zouhair.beneficiary_service.command.dto.CreateBeneficiaryRequestDTO;
import rouissiya.zouhair.beneficiary_service.command.dto.UpdateBeneficiaryRequestDTO;

@RestController
@RequestMapping("/commands/beneficiaries")
@PreAuthorize("hasAuthority('ADMIN')")
public class BeneficiaryCommandController {

    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    public BeneficiaryCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/create")
    public CompletableFuture<String> createBeneficiary(@RequestBody CreateBeneficiaryRequestDTO request) {
        return commandGateway.send(new CreateBeneficiaryCommand(
                UUID.randomUUID().toString(), request.nom(), request.prenom(), request.rib(), request.type()));
    }

    @PutMapping("/update")
    public CompletableFuture<String> updateBeneficiary(@RequestBody UpdateBeneficiaryRequestDTO request) {
        return commandGateway.send(new UpdateBeneficiaryCommand(
                request.beneficiaryId(), request.nom(), request.prenom(), request.rib(), request.type()));
    }

    @GetMapping("/events/{beneficiaryId}")
    public Stream<?> eventsByBeneficiary(@PathVariable String beneficiaryId) {
        return eventStore.readEvents(beneficiaryId).asStream();
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> exceptionHandler(Exception e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
