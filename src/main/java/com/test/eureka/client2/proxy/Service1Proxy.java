package com.test.eureka.client2.proxy;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "eureka-client-1")
public interface Service1Proxy {
    @GetMapping("/server")
    String server();
}
