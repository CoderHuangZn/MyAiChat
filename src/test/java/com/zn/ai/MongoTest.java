package com.zn.ai;

import com.zn.ai.entity.LocalChatMessage;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

@SpringBootTest
public class MongoTest {

    @Autowired
    private MongoTemplate mongoTemplate;

//    @Test
//    void testInsert() {
//        ChatMessage chatMessage = new ChatMessage();
//        chatMessage.setMessageId(1);
//        chatMessage.setContent("我是谁");
//        mongoTemplate.insert(chatMessage);
//    }

    @Test
    void testInsert() {
        LocalChatMessage chatMessage = new LocalChatMessage();
        chatMessage.setContent("你是谁");
        mongoTemplate.insert(chatMessage);
    }

    @Test
    void testFindById() {
        LocalChatMessage chatMessage = mongoTemplate.findById("69e86e2cc7dcf60fe8f05c83", LocalChatMessage.class);
        System.out.println(chatMessage);
    }

    @Test
    void testUpdate() {
        Criteria criteria = Criteria.where("_id").is("69e86e2cc7dcf60fe8f05c83");
        Query query = new Query(criteria);
        Update update = new Update().set("content", "AAA建材王哥");

        mongoTemplate.upsert(query, update, LocalChatMessage.class);
    }

    @Test
    void testRemove() {
        Query query = new Query(Criteria.where("_id").is("100"));
        mongoTemplate.remove(query, LocalChatMessage.class);
    }





}
