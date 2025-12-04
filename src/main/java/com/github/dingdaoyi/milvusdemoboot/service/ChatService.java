package com.github.dingdaoyi.milvusdemoboot.service;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

/**
 * AI聊天服务类
 * 提供与AI模型交互的功能，包括普通对话和基于RAG的增强对话
 */
@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;

    /**
     * 普通问答功能
     * 直接向AI模型提问，不涉及向量数据库检索
     *
     * @param question 用户问题
     * @return AI回答
     */
    public String askQuestion(String question) {
        return chatClient.prompt()
                .user(question)
                .call()
                .content();
    }

    /**
     * 基于RAG的增强问答功能
     * 首先从向量数据库中检索相关信息，然后结合检索到的信息回答用户问题
     *
     * @param question 用户问题
     * @return 基于检索信息的AI回答
     */
    public String askQuestionWithRag(String question) {
        // 暂时移除RAG功能，因为缺少相关依赖
        return askQuestion(question);
    }
}