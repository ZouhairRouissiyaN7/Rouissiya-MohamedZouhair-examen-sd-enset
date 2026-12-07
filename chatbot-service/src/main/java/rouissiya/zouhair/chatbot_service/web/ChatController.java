package rouissiya.zouhair.chatbot_service.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import rouissiya.zouhair.chatbot_service.dtos.ChatRequest;
import rouissiya.zouhair.chatbot_service.dtos.ChatResponse;
import rouissiya.zouhair.chatbot_service.services.ChatService;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ResponseEntity<ChatResponse> chat(
            @Valid @RequestBody ChatRequest request,
            @AuthenticationPrincipal Jwt jwt) {
        String bearerToken = jwt.getTokenValue();
        String reply = chatService.chat(request.message(), bearerToken);
        return ResponseEntity.ok(new ChatResponse(reply));
    }
}
