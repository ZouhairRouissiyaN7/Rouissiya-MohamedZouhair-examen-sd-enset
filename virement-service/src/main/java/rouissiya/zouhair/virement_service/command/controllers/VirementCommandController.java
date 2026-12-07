package rouissiya.zouhair.virement_service.command.controllers;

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
import rouissiya.zouhair.virement_service.command.commands.ChangeVirementEtatCommand;
import rouissiya.zouhair.virement_service.command.commands.CreateVirementCommand;
import rouissiya.zouhair.virement_service.command.dto.ChangeVirementEtatRequestDTO;
import rouissiya.zouhair.virement_service.command.dto.CreateVirementRequestDTO;

@RestController
@RequestMapping("/commands/virements")
@PreAuthorize("hasAuthority('ADMIN')")
public class VirementCommandController {

    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    public VirementCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/create")
    public CompletableFuture<String> createVirement(@RequestBody CreateVirementRequestDTO request) {
        return commandGateway.send(new CreateVirementCommand(
                UUID.randomUUID().toString(), request.beneficiaryId(), request.ribCompteDebite(),
                request.montant(), request.description(), request.date(), request.type()));
    }

    @PutMapping("/change-etat")
    public CompletableFuture<String> changeEtat(@RequestBody ChangeVirementEtatRequestDTO request) {
        return commandGateway.send(new ChangeVirementEtatCommand(request.virementId(), request.etat()));
    }

    @GetMapping("/events/{virementId}")
    public Stream<?> eventsByVirement(@PathVariable String virementId) {
        return eventStore.readEvents(virementId).asStream();
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> exceptionHandler(Exception e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
