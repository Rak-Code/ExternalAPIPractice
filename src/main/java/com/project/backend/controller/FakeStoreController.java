package com.project.backend.controller;

import com.project.backend.dto.ProductResponse;
import com.project.backend.integration.FakeStoreAPIProducts;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("api/products")
public class FakeStoreController {

    @Autowired
    private FakeStoreAPIProducts fakeStoreAPIProducts;

    @GetMapping
    public Flux<ProductResponse> getAllProducts(){
        return fakeStoreAPIProducts.getProducts();
    }
}
