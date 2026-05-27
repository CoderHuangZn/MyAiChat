package com.zn.ai.assistant;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

@AiService(
        wiringMode = AiServiceWiringMode.EXPLICIT,
        chatModel = "openAiChatModel",
        chatMemoryProvider = "testChatMemoryProvider",
        tools = "calculatorTools" // 配置工具
)
public interface SeparateChatAssistant {

    /**
     * SystemMessage 系统提示词,设定角色,塑造AI助手的专业身份,明确助手的能力范围。
     * SystemMessage的内容将在后台转换为SystemMessage对象，并于UserMessage一起发送给大语言模型。
     * SystemMessage的内容只会发送给大语言模型一次
     * 如果修改了SystemMessage的内容,新的SystemMessage会被重新发送给LLM,之前的聊天记忆会失效
     *
     * @param memoryId 记忆ID
     * @param message  用户发送消息
     * @return 响应内容
     */
    //@SystemMessage("你是我的好朋友,请用重庆话回答问题")
    @SystemMessage(fromResource = "system-prompt-template.txt")
    String chat(@MemoryId int memoryId, @UserMessage String message);

    /**
     * prompt多参数情况
     */
    @UserMessage("你是我的好朋友,请用粤语回答问题。{{userInputMessage}}")
    String chatOther(@MemoryId int memoryId, @V("userInputMessage") String message);

    /**
     * 系统提示词与V注解结合使用情况,模板中添加占位符相关信息
     */
    @SystemMessage(fromResource = "system-prompt-plus-template.txt")
    String chatPlus(@MemoryId int memoryId, @UserMessage String userMessage, @V("userName") String userName, @V("age") int age);

}
