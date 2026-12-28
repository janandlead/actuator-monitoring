package com.example.monitoring.controller;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HelloController {

    private final Counter helloRequests;

    public HelloController(MeterRegistry registry) {
        this.helloRequests = Counter.builder("demo.hello.requests")
                .description("Number of requests handled by the hello endpoint")
                .register(registry);
    }

    @GetMapping("/api/hello")
    public Map<String, String> hello() {
        helloRequests.increment();
        return Map.of("message", "Hello from Actuator Demo");
    }
}
