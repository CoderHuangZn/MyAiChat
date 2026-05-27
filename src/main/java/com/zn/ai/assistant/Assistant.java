package com.zn.ai.assistant;

import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

// 多个chatModel才需要指定chatModel相关,比如qwenChatModel,ollamaChatModel
@AiService(wiringMode = AiServiceWiringMode.EXPLICIT, chatModel = "openAiChatModel")
public interface Assistant {

    String chat(String userMessage);

}
