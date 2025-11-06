package com.mcp.mcp_tuto;



import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient openAiChatClient(OpenAiChatModel chatModel,
           ToolCallbackProvider tools) {
        

        return ChatClient.builder(chatModel)
                .defaultToolCallbacks(tools)
                .build();
    }


    @Bean
    public MessageWindowChatMemory chatMemory (){
        return MessageWindowChatMemory.builder()
               .maxMessages(500)
               .build();
    }
}

    

   
    
