package com.example.demo.controller;

import com.example.demo.model.CountryCities;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.converter.ListOutputConverter;
import org.springframework.ai.converter.MapOutputConverter;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/")
public class StructuredOutPutController {



//    http://localhost:8080/api/v1/chat-list?message=provide me IT cities in India?
//
//    http://localhost:8080/api/v1/chat-map?message=provide me IT cities details in India?
//
//    http://localhost:8080/api/v1/chat-bean?message=provide me IT cities in India?
//
//    http://localhost:8080/api/v1/chat-bean-list?message==provide me country and there cities details?

    private final ChatClient chatClient;

    public StructuredOutPutController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.defaultAdvisors(new SimpleLoggerAdvisor()).build();
    }

    @GetMapping("chat-bean")
    public ResponseEntity<CountryCities> chatBean(@RequestParam("message") String message) {
        CountryCities countryCities = chatClient
                .prompt()
                .user(message)
                .call().entity(CountryCities.class);
        return ResponseEntity.ok(countryCities);
    }

    @GetMapping("chat-list")
    public ResponseEntity<List<String>>chatList(@RequestParam("message")String message)
    {
        List<String>countryCities=chatClient
                .prompt()
                .user(message)
                .call()
                .entity(new ListOutputConverter());
        return ResponseEntity.ok(countryCities);
    }

    @GetMapping("chat-map")
    public ResponseEntity<Map<String,Object>>chatMap(@RequestParam("message")String message)
    {
        Map<String,Object>countryCities=chatClient
                .prompt()
                .user(message)
                .call()
                .entity(new MapOutputConverter());
        return ResponseEntity.ok(countryCities);
    }

    @GetMapping("chat-bean-list")
    public ResponseEntity<List<CountryCities>>chatBeanList(@RequestParam("message")String message)
    {
        List<CountryCities>countryCities=chatClient
                .prompt()
                .user(message)
                .call()
                .entity(new ParameterizedTypeReference<List<CountryCities>>() {
                });
        return ResponseEntity.ok(countryCities);
    }
}
