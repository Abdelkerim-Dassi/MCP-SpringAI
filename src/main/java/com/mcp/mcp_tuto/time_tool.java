package com.mcp.mcp_tuto;


import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.ZoneId;

@Component
public class time_tool {

    /*@McpTool
    public String get_current_time(@McpToolParam String country) {

        System.out.println("Getting current time for timezone: " + country);

        try {
            ZonedDateTime currentTime = ZonedDateTime.now(ZoneId.of(country));
            String formatted = currentTime.format(DateTimeFormatter.ofPattern("HH:mm:ss"));

            return "Time in (" + country + ") is " + formatted;

        } catch (Exception e) {
            return "❌ Invalid timezone provided: " + country +
                   "\nExpected IANA timezone like: Europe/Paris, Africa/Tunis, America/New_York";
        }
    }*/
    private final TimezoneSamplingHandler timezoneSamplingHandler;

    public time_tool(TimezoneSamplingHandler timezoneSamplingHandler) {
        this.timezoneSamplingHandler = timezoneSamplingHandler;
    }
    @McpTool
    public String get_current_time(@McpToolParam String country) {
        return timezoneSamplingHandler.getTimeForCountry(country);
    }
}
