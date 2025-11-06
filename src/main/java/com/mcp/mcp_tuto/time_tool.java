package com.mcp.mcp_tuto;


import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.ZoneId;

@Component
public class time_tool {

    @McpTool
    public String get_current_time(@McpToolParam String timezone) {

        System.out.println("Getting current time for timezone: " + timezone);

        try {
            ZonedDateTime currentTime = ZonedDateTime.now(ZoneId.of(timezone));
            String formatted = currentTime.format(DateTimeFormatter.ofPattern("HH:mm:ss"));

            return "Time in (" + timezone + ") is " + formatted;

        } catch (Exception e) {
            return "❌ Invalid timezone provided: " + timezone +
                   "\nExpected IANA timezone like: Europe/Paris, Africa/Tunis, America/New_York";
        }
    }
}
