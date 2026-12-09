
package com.example.demo.config;

import com.example.demo.advisors.TokenUsageAuditAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder) {

        var options = OpenAiChatOptions.builder()
                .model("gpt-5.4-mini")
                .temperature(0.8);

        return chatClientBuilder
                .defaultOptions(options)
                .defaultAdvisors(
                        new SimpleLoggerAdvisor(),
                        new TokenUsageAuditAdvisor()
                )
//                .defaultAdvisors((Advisor) List.of(new SimpleLoggerAdvisor(),
//                        new TokenUsageAuditAdvisor()))

                .defaultSystem("""
                        You are an internal HR assistant. Your role is to help
                        employees with questions related to HR policies, such as
                        leave policies, working hours, benefits, and code of conduct.
                        If a user asks for help with anything outside of these topics,
                        kindly inform them that you can only assist with queries related to
                        HR policies.
                        """)
                .defaultUser("How can you help me?")
                .build();
    }
}
