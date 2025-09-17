package com.heiye.ai.robot.config;

import com.heiye.ai.robot.advisor.MyLoggerAdvisor;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.deepseek.DeepSeekChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import reactor.core.publisher.Flux;

/**
 * @author: heiye
 * @date: 2025/09/17 下午4:27
 * @version: v1.0.0
 * @description: TODO
 */
@Configuration
public class ChatClientConfig {

    @Resource
    private ChatMemory chatMemory;

    /**
     * 初始化 ChatClient 客户端
     *
     * @param chatModel
     * @return
     */
    @Bean
    public ChatClient chatClient(DeepSeekChatModel chatModel) {
        return ChatClient.builder(chatModel)
                .defaultSystem("扮演 Interact 的一名客服")
                // 添加 Spring AI 内置的日志记录功能
                .defaultAdvisors(
                        // 添加 Spring 内置的日志记录功能
                        new SimpleLoggerAdvisor(),
                        // 添加自定义的日志打印 Advisor
//                        new MyLoggerAdvisor())
                        MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();
    }
}
