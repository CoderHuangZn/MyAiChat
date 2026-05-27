package com.zn.ai.assistant.config;

import com.zn.ai.store.MongoChatMemoryStore;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class ZnAgentConfig {

    @Autowired
    private MongoChatMemoryStore mongoChatMemoryStore;

    @Autowired
    private EmbeddingModel embeddingModel;

    @Autowired
    private EmbeddingStore<TextSegment> embeddingStore;

    /**
     * 聊天记忆配置,存储到mongodb中,最长对话长度设置为20
     *
     * @return 聊天集体提供者
     */
    @Bean
    public ChatMemoryProvider znChatMemoryProvider() {
        return memoryId ->
                MessageWindowChatMemory
                        .builder()
                        .id(memoryId)
                        .maxMessages(20)
                        // 使用自定义的聊天记忆存储,聊天数据存储到mongodb
                        .chatMemoryStore(mongoChatMemoryStore)
                        .build();
    }

    /**
     * 集成Pinecone向量数据库进行匹配
     */
    @Bean
    public ContentRetriever znContentRetrieverPinecone() {
        // 创建一个 EmbeddingStoreContentRetriever 对象，用于从嵌入存储中检索内容
        return EmbeddingStoreContentRetriever
                .builder()
                // 设置用于生成嵌入向量的嵌入模型
                .embeddingModel(embeddingModel)
                // 指定要使用的嵌入存储
                .embeddingStore(embeddingStore)
                // 设置最大检索结果数量，这里表示最多返回 1 条匹配结果
                .maxResults(1)
                // 设置最小得分阈值，只有得分大于等于 0.8 的结果才会被返回
                .minScore(0.8)
                // 构建最终的 EmbeddingStoreContentRetriever 实例
                .build();
    }

    /**
     * 检索增强生成,这里是吧本地知识库信息加载到内存中,只是个示例,具体场景不可能将数据放在内存中。
     *
     * @return
     */
//    @Bean
//    public ContentRetriever znContentRetriever() {
//        // 使用FileSystemDocumentLoader读取指定目录下的知识库文档
//        // 并使用默认的文档解析器对文档进行解析
//        // 医院信息
//        Document hospitalInfoDocument = FileSystemDocumentLoader.loadDocument("D:/资料/RAGTest/医院信息.md");
//        // 流程信息
//        Document processDocument = FileSystemDocumentLoader.loadDocument("D:/资料/RAGTest/就医流程.md");
//        // 科室信息
//        Document departmentDocument = FileSystemDocumentLoader.loadDocument("D:/资料/RAGTest/科室信息.md");
//        // 骨科科室信息
//        Document orthopedicsDepartmentDocument =
//                FileSystemDocumentLoader.loadDocument("D:/资料/RAGTest/骨科科室信息.md");
//        // 烧伤科室信息
//        Document burnDepartmentDocument = FileSystemDocumentLoader.loadDocument("D:/资料/RAGTest/烧伤科科室信息.md");
//
//        List<Document> documentList = Arrays.asList(hospitalInfoDocument,processDocument,departmentDocument,orthopedicsDepartmentDocument,burnDepartmentDocument);
//
//        // 使用内存进行向量存储
//        InMemoryEmbeddingStore<TextSegment> embeddingStore = new InMemoryEmbeddingStore<>();
//        // 使用默认的文档分割器
//        EmbeddingStoreIngestor.ingest(documentList, embeddingStore);
//
//        // 从嵌入存储里检索和查询相关信息
//        return EmbeddingStoreContentRetriever.from(embeddingStore);
//    }


}
