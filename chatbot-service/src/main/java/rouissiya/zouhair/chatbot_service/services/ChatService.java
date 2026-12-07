package rouissiya.zouhair.chatbot_service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;
import rouissiya.zouhair.chatbot_service.mcp.McpToolCatalog;

import java.util.List;
import java.util.Map;

@Service
public class ChatService {

    private static final Logger log = LoggerFactory.getLogger(ChatService.class);
    private static final int MAX_STEPS = 5;

    private final ChatModel chatModel;
    private final McpToolCatalog catalog;
    private final ObjectMapper objectMapper;

    public ChatService(ChatModel chatModel, McpToolCatalog catalog) {
        this.chatModel = chatModel;
        this.catalog = catalog;
        this.objectMapper = new ObjectMapper();
    }

    public String chat(String userMessage, String bearerToken) {
        try (McpToolCatalog.Session session = catalog.open()) {
            String systemPrompt = buildSystemPrompt(session);
            StringBuilder history = new StringBuilder();
            history.append("Question: ").append(userMessage).append("\n");

            for (int step = 0; step < MAX_STEPS; step++) {
                String response = callLlm(systemPrompt, history.toString());
                log.info("Step {}: {}", step, response);

                try {
                    @SuppressWarnings("unchecked")
                    Map<String, Object> parsed = objectMapper.readValue(response, Map.class);
                    String action = (String) parsed.get("action");

                    if ("answer".equals(action)) {
                        return (String) parsed.get("answer");
                    } else if ("tool".equals(action)) {
                        String toolName = (String) parsed.get("tool");
                        Object rawArgs = parsed.get("arguments");
                        @SuppressWarnings("unchecked")
                        Map<String, Object> arguments = rawArgs instanceof Map<?, ?> m
                                ? (Map<String, Object>) m
                                : Map.of();

                        if (!session.hasTool(toolName)) {
                            history.append("Observation: outil inconnu ").append(toolName).append("\n");
                            continue;
                        }

                        String result = session.call(toolName, arguments, bearerToken);
                        history.append("Action: appel de ").append(toolName).append("\n");
                        history.append("Observation: ").append(result).append("\n");
                    } else {
                        return response;
                    }
                } catch (Exception e) {
                    return response;
                }
            }
            return "Je n'ai pas pu repondre apres " + MAX_STEPS + " etapes.";
        }
    }

    private String callLlm(String systemPrompt, String userContent) {
        Prompt prompt = new Prompt(List.of(
                new SystemMessage(systemPrompt),
                new UserMessage(userContent)));
        return chatModel.call(prompt).getResult().getOutput().getText();
    }

    private String buildSystemPrompt(McpToolCatalog.Session session) {
        return """
                Tu es un assistant bancaire intelligent. Tu peux interroger les services de beneficiaires et de virements.

                Reponds UNIQUEMENT en JSON valide avec l'une des deux structures suivantes :

                Pour appeler un outil :
                {"action": "tool", "tool": "<nom_outil>", "arguments": {<parametres>}}

                Pour repondre directement :
                {"action": "answer", "answer": "<ta reponse en francais>"}

                Outils disponibles :
                """ + session.describe();
    }
}
