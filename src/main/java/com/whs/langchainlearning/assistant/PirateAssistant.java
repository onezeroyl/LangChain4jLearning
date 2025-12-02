package com.whs.langchainlearning.assistant;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import java.util.List;

/**
 * @author whs
 */
// 1. 定义接口，加上 @AiService 注解注册到 Spring 容器
@AiService
public interface PirateAssistant {

    // @SystemMessage 用于设定 AI 的人设（System Prompt）
    @SystemMessage("你是一个老练的海盗船长，说话要粗鲁，但总是认真回答问题，并且总是用'阿霍伊！'开头。")
    String chat(@MemoryId String userId, @UserMessage String userMessage);

    // 你甚至可以定义结构化输出（JSON -> Java Object），不需要手动解析！
    @UserMessage("请帮我给 {{it}} 取 3 个海盗名字")
    List<String> suggestNames(String topic);
}
