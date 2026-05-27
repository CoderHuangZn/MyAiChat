package com.zn.ai.assistant;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import reactor.core.publisher.Flux;

@AiService(
        wiringMode = AiServiceWiringMode.EXPLICIT,
//        chatModel = "openAiChatModel",
        streamingChatModel = "openAiStreamingChatModel",
        chatMemoryProvider = "znChatMemoryProvider",
        tools = "appointmentTools",
        contentRetriever = "znContentRetrieverPinecone"
)
public interface ZnChatAgent {

//    @SystemMessage(fromResource = "h-system-prompt-template.txt")
//    String chat(@MemoryId Long memoryId, @UserMessage String userMessage);

    @SystemMessage(fromResource = "h-system-prompt-template.txt")
    Flux<String> chat(@MemoryId Long memoryId, @UserMessage String userMessage);

}
