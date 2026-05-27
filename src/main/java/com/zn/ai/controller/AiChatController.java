package com.zn.ai.controller;

import com.zn.ai.assistant.ZnChatAgent;
import com.zn.ai.entity.ChatForm;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@Tag(name = "智能小黄")
@RestController
@RequestMapping("/ai")
public class AiChatController {

    @Autowired
    private ZnChatAgent znChatAgent;

    @Operation(summary = "对话")
    @PostMapping(value = "/chat", produces = "text/stream;charset=utf-8")
    public Flux<String> aiChat(@RequestBody ChatForm chatForm) {
        return znChatAgent.chat(chatForm.getMemoryId(), chatForm.getUserMessage());
    }

}
