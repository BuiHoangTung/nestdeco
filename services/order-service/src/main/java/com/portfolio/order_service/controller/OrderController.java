package com.portfolio.order_service.controller;


import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("api/orders")
public class OrderController {
    private final DiscoveryClient discoveryClient;
    private final RestClient restClient;

    public OrderController(DiscoveryClient discoveryClient) {
        this.discoveryClient = discoveryClient;
        this.restClient = RestClient.builder().build();
    }

    @GetMapping
    public String testGetHello() {
        ServiceInstance serviceInstance = discoveryClient.getInstances("nestdeco-monolith").getFirst();
        String response = restClient.get()
                .uri(serviceInstance.getUri() + "/api/v1/hello")
                .retrieve()
                .body(String.class);
        return response;
    }
}
