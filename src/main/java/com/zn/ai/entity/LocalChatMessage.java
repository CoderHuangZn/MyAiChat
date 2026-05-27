package com.zn.ai.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document("chat_message")
public class LocalChatMessage {

    /**
     * 唯一标识,映射到MongoDB文档的 _id 字段
     */
    @Id
    private ObjectId messageId;

    private String memoryId;

    /**
     * 存储当前聊天记录列表的json字符串
     */
    private String content;

}
