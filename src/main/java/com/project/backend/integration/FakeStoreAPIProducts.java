package com.project.backend.integration;

import com.project.backend.dto.ProductResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

@Service
public class FakeStoreAPIProducts {

    @Autowired
    public WebClient webClient;

    public Flux<ProductResponse> getProducts(){
        return webClient
                .get()
                .uri("https://fakestoreapi.com/products")
                .retrieve()
                .bodyToFlux(ProductResponse.class);

    }
}
