package com.example.supervisoragent.controller;

import dev.langchain4j.agentic.supervisor.SupervisorAgent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai-support")
public class AiSupportController {
    //private JavaTechieAgent agent;
    //private OrderSupportAgent orderSupportAgent;
    private final SupervisorAgent supervisorAgent;

    public AiSupportController(SupervisorAgent spAgent) {
        this.supervisorAgent = spAgent;
    }

    @GetMapping("/supervisor")
    public String superVisorSupport(@RequestParam String request) {
        return supervisorAgent.invoke(request);
    }
}
