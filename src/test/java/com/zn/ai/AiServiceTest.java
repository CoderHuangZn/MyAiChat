package com.zn.ai;

import com.zn.ai.assistant.Assistant;
import com.zn.ai.assistant.MemoryAssistant;
import com.zn.ai.assistant.SeparateChatAssistant;
import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;

@SpringBootTest
public class AiServiceTest {

    @Autowired
    private OpenAiChatModel openAiChatModel;

    @Test
    void testChat() {
        Assistant assistant = AiServices.create(Assistant.class, openAiChatModel);
        String answer = assistant.chat("你是谁?");
        System.out.println(answer);
    }

    @Autowired
    private Assistant assistant;

    @Test
    void testAssistant() {
        String answer = assistant.chat("今天天气如何?");
        System.out.println(answer);
    }

    @Test
    void testChatMemory() {

        // 第一轮对话
        String answer1 = assistant.chat("我是小黄");
        System.out.println(answer1);

        // 第二轮对话,没有记忆 我无法知道你的具体身份，因为你没有提供任何个人信息。
        String answer2 = assistant.chat("我是谁?");
        System.out.println(answer2);

    }

    @Test
    void testChatMemoryUp() {

        // 第一轮对话
        UserMessage firstMessage = UserMessage.userMessage("我是小黄");
        ChatResponse firstRes = openAiChatModel.chat(firstMessage);
        AiMessage firstAiMessage = firstRes.aiMessage();
        // 输出大语言模型回复
        System.out.println(firstAiMessage.text());

        // 第二轮对话
        UserMessage secondMessage = UserMessage.userMessage("你知道我是谁吗?");
        ChatResponse secondRes = openAiChatModel.chat(Arrays.asList(firstMessage, firstAiMessage, secondMessage));
        AiMessage secondAiMessage = secondRes.aiMessage();

        System.out.println(secondAiMessage.text());

    }

    @Test
    void testAssistantMemoryUp() {

        // 支持多少会话记忆
        MessageWindowChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(10);

        Assistant assistant = AiServices
                .builder(Assistant.class)
                .chatLanguageModel(openAiChatModel)
                .chatMemory(chatMemory)
                .build();

        String firstAnswer = assistant.chat("我是小黄");
        System.out.println(firstAnswer);
        String secondAnswer = assistant.chat("你知道我是谁吗?");
        System.out.println(secondAnswer);
    }

    @Autowired
    private MemoryAssistant memoryAssistant;

    @Test
    void testAssistantMemoryPro() {
        String firstAnswer = memoryAssistant.chat("面试官你好,我是张三");
        System.out.println(firstAnswer);
        String secondAnswer = memoryAssistant.chat("我是谁?");
        System.out.println(secondAnswer);
    }

    @Autowired
    private SeparateChatAssistant separateChatAssistant;

    @Test
    void testAssistantSeparateMemory() {
        String firstAnswer = separateChatAssistant.chat(1, "我是张三");
        System.out.println(firstAnswer);
        String secondAnswer = separateChatAssistant.chat(1, "所以,我是谁?");
        System.out.println(secondAnswer);

        // 会被隔离开
        String thirdAnswer = separateChatAssistant.chat(2, "猜猜我是谁?");
        System.out.println(thirdAnswer);
    }

    @Test
    void testAssistantSeparateMemory1() {
        String firstAnswer = separateChatAssistant.chat(4, "今天几号，老辈子");
        System.out.println(firstAnswer);
    }

    @Test
    void testAssistantPromptPlus() {
        String firstAnswer = separateChatAssistant.chatPlus(5, "宝宝我是谁?","小黄",22);
        System.out.println(firstAnswer);
    }


}
