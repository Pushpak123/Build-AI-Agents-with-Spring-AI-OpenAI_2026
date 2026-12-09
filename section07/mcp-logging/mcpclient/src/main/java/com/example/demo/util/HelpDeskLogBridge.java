package com.example.demo.util;


import io.modelcontextprotocol.spec.McpSchema;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.mcp.annotation.McpLogging;
import org.springframework.stereotype.Component;

@Component
public class HelpDeskLogBridge {
    private static final Logger LOGGER= LoggerFactory.getLogger(HelpDeskLogBridge.class);

    @McpLogging(clients = "eazybytes") //get this clients from application.properties url 8090
    public void onServerLog(McpSchema.LoggingLevel level,
                            String source,
                            String message)
    {
        LOGGER.info("Received log from server - Level: {}, Source: {}, Message: {}", level, source, message);

    }


}
