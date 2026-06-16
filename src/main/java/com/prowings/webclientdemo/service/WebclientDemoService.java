package com.prowings.webclientdemo.service;

import com.prowings.webclientdemo.model.Product;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

@Service
@Slf4j
public class WebclientDemoService {

    private WebClient webClient;

    public WebclientDemoService(WebClient webClient) {
        this.webClient = webClient;
    }

//    public Mono<Product> getProduct(long id)
//    {
//        return webClient
//                .get()
//                .uri("https://dummyjson.com/products/{id}", id)        .retrieve()
//                .bodyToMono(Product.class)
//
//                .onErrorResume(WebClientResponseException.class, ex -> {
//
//                    log.error("Error occurred", ex);
//                    log.error("status code : {}", ex.getStatusCode());
//
//                    return Mono.just(
//                            new Product(1L,"aaa",12345d,"in stock","abcd","aasdsdfsd")
//                    );
//                });
//    }


    public Mono<Product> getProduct(long id)
    {
        return webClient
                .get()
                .uri("https://dummyjson.com/products/{id}", id)
                .retrieve()
                .onStatus(
                        status -> status.is4xxClientError(),

                        response -> Mono.error(
                                new RuntimeException(
                                        "Client Error"
                                )
                        )
                )
                .bodyToMono(Product.class);
    }
}
