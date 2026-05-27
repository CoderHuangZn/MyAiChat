package com.zn.ai.assistant;

import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

@AiService(
        wiringMode = AiServiceWiringMode.EXPLICIT,
        chatModel = "openAiChatModel",
        chatMemory = "testChatMemory"
)
public interface MemoryAssistant {

    /**
     * V注解,明确指定传递参数名称。如果有2个或2个以上的参数,为了结合用户提示词，就得使用V注解
     * @param message 用户消息
     * @return 响应结果
     */
    @UserMessage("你是一名专业HR.{{message}}")
    String chat(@V("message") String message);

}
