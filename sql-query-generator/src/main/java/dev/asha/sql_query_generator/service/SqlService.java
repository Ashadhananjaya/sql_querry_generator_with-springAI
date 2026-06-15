package dev.asha.sql_query_generator.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class SqlService {

    private final ChatClient chatClient;

    public SqlService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String generateSql(String prompt) {

        String finalPrompt =
                "Convert this into SQL query only: " + prompt;

        return chatClient.prompt(finalPrompt)
                .call()
                .content();
    }
}