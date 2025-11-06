package com.mcp.mcp_tuto;


import org.springaicommunity.mcp.annotation.McpSampling;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.ZoneId;

@Component
public class TimezoneSamplingHandler {

    private final ChatClient chatClient;

    public TimezoneSamplingHandler(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @McpSampling(clients = "mcp-server-time")
    public String getTimeForCountry(String country) {

        // Ask the model to return ONLY the timezone
        String prompt = "Return only the IANA timezone for the country or city \"" + country +
                "\". Example: Europe/Paris. Do not add explanations.";

        String timezone = chatClient.prompt(prompt).call().content();

        try {
            ZonedDateTime now = ZonedDateTime.now(ZoneId.of(timezone));
            String formattedTime = now.format(DateTimeFormatter.ofPattern("HH:mm:ss"));

            return "Current time in " + country + " (" + timezone + ") is: " + formattedTime;

        } catch (Exception e) {
            return "Could not process timezone: " + timezone;
        }
    }
}
