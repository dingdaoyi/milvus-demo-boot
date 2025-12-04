package com.github.dingdaoyi.milvusdemoboot.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * AI代理服务类
 * 实现更复杂的对话逻辑，可以处理多轮对话和复杂任务
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AgentService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;

    /**
     * 执行单次问答任务
     *
     * @param question 用户问题
     * @return AI回答
     */
    public String executeTask(String question) {
        log.info("执行AI任务: {}", question);
        QuestionAnswerAdvisor answerAdvisor = QuestionAnswerAdvisor.builder(vectorStore)
                .searchRequest(SearchRequest.builder().similarityThreshold(0.8d).topK(10).build())
                .build();
        return chatClient.prompt()
                .advisors(answerAdvisor)
                .user(question)
                .call()
                .content();
    }

    /**
     * 执行带上下文的对话任务
     *
     * @param question 用户问题
     * @param context 上下文信息
     * @return AI回答
     */
    public String executeTaskWithContext(String question, Map<String, Object> context) {
        log.info("执行带上下文的AI任务: {}, 上下文: {}", question, context);

        var prompt = chatClient.prompt();

        // 添加上下文信息
        context.forEach((item,v)->{
            prompt.system(item);
        });

        return prompt.user(question)
                .call()
                .content();
    }
}
