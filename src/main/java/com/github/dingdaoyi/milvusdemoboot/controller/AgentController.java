package com.github.dingdaoyi.milvusdemoboot.controller;

import com.github.dingdaoyi.milvusdemoboot.service.AgentService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/agent")
@AllArgsConstructor
public class AgentController {

    private final AgentService agentService;

    @Operation(summary = "执行AI代理任务")
    @PostMapping("/execute")
    public ResponseEntity<String> executeTask(@RequestParam String task) {
        String response = agentService.executeTask(task);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "执行带上下文的AI代理任务")
    @PostMapping("/execute-with-context")
    public ResponseEntity<String> executeTaskWithContext(
            @RequestParam String task,
            @RequestBody Map<String, Object> context) {
        String response = agentService.executeTaskWithContext(task, context);
        return ResponseEntity.ok(response);
    }
}