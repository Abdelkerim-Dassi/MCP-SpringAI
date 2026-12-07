# MCP server with Spring AI

A **Model Context Protocol (MCP)** server built with **Spring Boot 3.5** and **Spring AI 1.1**'s annotation-based MCP support. It exposes a `get_current_time` tool that any MCP client can call, such as Claude Desktop, Cursor or a Spring AI agent.

The tool takes free-text input like "Tunisia", "Tokyo" or "the west coast of the US". It uses an LLM to resolve the location to an IANA timezone, then computes the time in plain Java. The model handles the fuzzy part (understanding the place) and deterministic code handles the exact part (the clock).

## How it works

```
MCP client ──► get_current_time("Tunisia")              (@McpTool)
                     │
                     ▼
        TimezoneSamplingHandler                          (@McpSampling)
          LLM (OpenAI via Spring AI ChatClient):
          "Return only the IANA timezone for Tunisia" ──► "Africa/Tunis"
                     │
                     ▼
        ZonedDateTime.now(ZoneId.of("Africa/Tunis"))
                     │
                     ▼
        "Current time in Tunisia (Africa/Tunis) is: 14:32:07"
```

- **`time_tool`**: declares the tool with `@McpTool` / `@McpToolParam`. The annotation scanner registers it automatically, with no manual tool wiring.
- **`TimezoneSamplingHandler`**: prompts the model to return *only* an IANA zone ID, then validates it through `ZoneId.of(...)`. If the model returns anything invalid, the tool sends back a clean error instead of a wrong time.
- **`ChatClientConfig`**: builds the OpenAI `ChatClient` with the MCP tool callbacks and a message-window chat memory.
- **Transport:** streamable HTTP over WebFlux (`spring-ai-starter-mcp-server-webflux`).

## Stack

| Layer | Choice |
|---|---|
| Framework | Spring Boot 3.5, Spring AI 1.1 (MCP annotations), Java 21 |
| MCP | Server (WebFlux, streamable HTTP) + client starter |
| LLM | OpenAI via `spring-ai-starter-model-openai` |

## Run it

Requirements: Java 21 and an OpenAI API key.

```bash
export OPENAI_API_KEY=sk-...
./mvnw spring-boot:run
```

The server starts on `http://localhost:8080` as **`mcp-server-time`**.

### Connect an MCP client

Point any client that supports streamable HTTP at the server's MCP endpoint (Spring AI's default is `/mcp`):

```json
{
  "mcpServers": {
    "time": { "url": "http://localhost:8080/mcp" }
  }
}
```

Then ask the client something like *"What time is it in Tunisia right now?"* and it calls `get_current_time`.

You can also explore the tool interactively with the MCP Inspector:

```bash
npx @modelcontextprotocol/inspector
```

## Project layout

```
src/main/java/com/mcp/mcp_tuto/
├── McpTutoApplication.java       # Spring Boot entry point
├── time_tool.java                # @McpTool get_current_time
├── TimezoneSamplingHandler.java  # LLM → IANA timezone → current time
└── ChatClientConfig.java         # OpenAI ChatClient + tool callbacks + memory
src/main/resources/application.yaml   # MCP server name, protocol, OpenAI key
```
