package com.zn.ai.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChatForm {

    /**
     * 对话ID
     */
    private Long memoryId;

    /**
     * 用户消息
     */
    private String userMessage;


}
