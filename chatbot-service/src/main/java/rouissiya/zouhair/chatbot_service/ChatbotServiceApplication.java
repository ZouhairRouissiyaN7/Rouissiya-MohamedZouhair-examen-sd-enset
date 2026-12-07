package rouissiya.zouhair.chatbot_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import rouissiya.zouhair.chatbot_service.mcp.McpProperties;

@SpringBootApplication
@EnableConfigurationProperties(McpProperties.class)
public class ChatbotServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ChatbotServiceApplication.class, args);
    }
}
