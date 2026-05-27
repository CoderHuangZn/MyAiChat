package com.zn.ai;

import dev.langchain4j.model.openai.OpenAiChatModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class LlmTest {

    @Autowired
    private OpenAiChatModel openAiChatModel;


    @Test
    void testGtp() {
        OpenAiChatModel model = OpenAiChatModel.builder()
                .baseUrl("http://langchain4j.dev/demo/openai/v1")
                .apiKey("demo")
                .modelName("gpt-4o-mini")
                .build();

        String answer = model.chat("你好");
        System.out.println(answer);
    }

    @Test
    void testDeepSeek(){
        String answer = openAiChatModel.chat("你是谁?");
        System.out.println(answer);
    }

}
