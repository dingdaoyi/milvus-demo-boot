package com.github.dingdaoyi.milvusdemoboot.service;

import jakarta.annotation.Resource;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class MilvusService {

    private static final Logger logger = LoggerFactory.getLogger(MilvusService.class);

    @Resource
    private VectorStore vectorStore;

    public void saveDocument(List<Document> documents) {
        try {
            this.vectorStore.add(documents);
            logger.info("成功插入 {} 个文档到Milvus", documents.size());
        } catch (Exception e) {
            logger.error("插入文档到Milvus失败", e);
            throw new RuntimeException("Failed to insert documents into Milvus", e);
        }
    }

    public List<Document> searchData(String data) {
       return vectorStore.similaritySearch(SearchRequest.builder()
                        .query(data)
                        .topK(10)
                .build());
    }
}
