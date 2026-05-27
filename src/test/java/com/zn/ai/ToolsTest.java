package com.zn.ai;

import com.zn.ai.assistant.SeparateChatAssistant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ToolsTest {

    @Autowired
    private SeparateChatAssistant separateChatAssistant;

    @Test
    void testCalculator(){
        String answer = separateChatAssistant.chat(10,"1+2等于多少,18-16等于多少");
        System.out.println(answer);
    }

}
