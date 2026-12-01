package com.growmighty.lectures.firstday.cart.infrastructure.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class CartClientConfig {

    // [k8s 전환] @LoadBalanced / @Primary 빌더 2종 세트 은퇴.
    // http://product-service 는 이제 쿠버네티스 DNS 가 해석하고,
    // 파드 간 분배는 Service 가 해준다. 우리는 그냥 평범한 RestClient 면 된다.
    @Bean
    RestClient productRestClient(
            @Value("${cart.client.product-base-url:http://product-service}") String baseUrl) {
        return RestClient.builder().baseUrl(baseUrl).build();
    }
}
