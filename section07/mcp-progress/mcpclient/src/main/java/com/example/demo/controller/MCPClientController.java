package com.example.demo.controller;

import com.example.demo.util.ToolUtil;
import io.modelcontextprotocol.client.McpSyncClient;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.support.ToolUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/")
public class MCPClientController {
    private final ChatClient chatClient;
    private final List<McpSyncClient>mcpSyncClients;


    public MCPClientController(ChatClient.Builder chatClientBuilder,
                               List<McpSyncClient> mcpSyncClients) {
        this.chatClient = chatClientBuilder.defaultAdvisors(new SimpleLoggerAdvisor()).build();
        this.mcpSyncClients = mcpSyncClients;
    }

    @GetMapping("chat")
    public String chat(@RequestHeader(value = "username",required = false)String username,
                       @RequestParam("message")String message)
    {
        ToolCallback[] toolCallbacks= ToolUtil.selectToolsFor(mcpSyncClients,"helpdesk-mcp-server",null);
        return chatClient.prompt()
                .user(message+ " My username is " + username)
                .tools(toolCallbacks)
                .toolContext(Map.of("progressToken", UUID.randomUUID().toString()))
                .call()
                .content();
    }
}
