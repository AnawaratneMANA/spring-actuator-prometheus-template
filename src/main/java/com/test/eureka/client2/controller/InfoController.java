package com.test.eureka.client2.controller;

import com.test.eureka.client2.proxy.Service1Proxy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
class InfoController {

    private static final Logger log = LoggerFactory.getLogger(InfoController.class);
    @Value("${spring.application.name}")
    private String appName;

    private final Service1Proxy service1Proxy;

    InfoController(Service1Proxy service1Proxy) {
        this.service1Proxy = service1Proxy;
    }

    @GetMapping("/ihh-demo")
    String server() {
        return "Service Name -  " + appName;
    }

    @GetMapping("/external-server")
    String externalServer() {
        return service1Proxy.server();
    }

    @GetMapping("/circuit-breaker")
    public String circuitBreakerEndpoint(@RequestParam(defaultValue = "false") boolean fail,
                                         @RequestParam(defaultValue = "0") long delayMs) throws InterruptedException {
        if (delayMs > 0) Thread.sleep(delayMs);
        if (fail) throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Simulated failure");
        log.info("Circuit breaker endpoint request received from eureka-client-1");
        return "eureka-client-2 OK  " + appName;
    }
}
