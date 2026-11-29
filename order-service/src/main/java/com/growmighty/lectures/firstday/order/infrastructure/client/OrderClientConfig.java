package com.growmighty.lectures.firstday.order.infrastructure.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.web.client.RestClient;

@Configuration
public class OrderClientConfig {

    // Eureka 클라이언트가 LB 빌더를 가져가 등록 요청까지 로드밸런싱하지 않게 한다.
    @Bean
    @Primary
    RestClient.Builder plainRestClientBuilder() {
        return RestClient.builder();
    }

    @Bean
    @LoadBalanced
    RestClient.Builder loadBalancedRestClientBuilder() {
        return RestClient.builder();
    }

    @Bean
    RestClient productRestClient(
            @LoadBalanced RestClient.Builder builder,
            @Value("${order.client.product-base-url:http://product-service}") String baseUrl) {
        return builder.clone().baseUrl(baseUrl).build();
    }

    @Bean
    RestClient paymentRestClient(
            @LoadBalanced RestClient.Builder builder,
            @Value("${order.client.payment-base-url:http://payment-service}") String baseUrl) {
        return builder.clone().baseUrl(baseUrl).build();
    }
}
