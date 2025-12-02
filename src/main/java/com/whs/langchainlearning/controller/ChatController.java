package com.whs.langchainlearning.controller;

import com.whs.langchainlearning.assistant.PirateAssistant;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author whs
 */
@RestController
public class ChatController {

    private final PirateAssistant pirateAssistant;

    // Spring 自动注入代理实现类
    public ChatController(PirateAssistant pirateAssistant) {
        this.pirateAssistant = pirateAssistant;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String msg) {
        // 像调用普通 Service 一样调用 AI
        return pirateAssistant.chat("-1", msg);
    }
}