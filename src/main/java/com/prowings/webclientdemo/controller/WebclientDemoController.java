package com.prowings.webclientdemo.controller;

import com.prowings.webclientdemo.model.Product;
import com.prowings.webclientdemo.service.WebclientDemoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class WebclientDemoController {

    private WebclientDemoService webclientDemoService;

    public WebclientDemoController(WebclientDemoService webclientDemoService) {
        this.webclientDemoService = webclientDemoService;
    }

    @GetMapping("/products/{id}")
    public Mono<String> getProductById(@PathVariable("id") long id)
    {
        return webclientDemoService.getProduct(id).map(Product::title);
    }
}
