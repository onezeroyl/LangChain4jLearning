package com.whs.langchainlearning.config;

import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MemoryConfig {

    // ChatMemoryProvider 是工厂模式，根据 memoryId 创建或获取记忆
    @Bean
    public ChatMemoryProvider chatMemoryProvider() {
        return memoryId -> MessageWindowChatMemory.builder().id(memoryId)
            .maxMessages(10) // 只保留最近 10 条消息（5轮对话）
            .build();
    }
}