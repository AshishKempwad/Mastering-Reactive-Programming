package com.akempwad.sec05.assignment;

import com.akempwad.common.AbstractHttpClient;
import com.akempwad.common.Util;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

public class ExternalServiceClient extends AbstractHttpClient {

    public Mono<String> getProductNameMain(int productId){
        return this.httpClient
                .get()
                .uri("/demo03/product/" + productId)
                .responseContent()
                .asString()
                .next();
    }
    public Mono<String> getProductNameInCaseOfFallback(int productId){
        return this.httpClient
                .get()
                .uri("/demo03/timeout-fallback/product/" + productId)
                .responseContent()
                .asString()
                .next();
    }

    public Mono<String> getProductNameInCaseOfEmpty(int productId){
        return this.httpClient
                .get()
                .uri("/demo03/empty-fallback/product/" + productId)
                .responseContent()
                .asString()
                .next();
    }

    public Mono<String> getProductName(int product){
         return getProductNameMain(product)
                .timeout(Duration.ofSeconds(2),getProductNameInCaseOfFallback(product))
                .switchIfEmpty(getProductNameInCaseOfEmpty(product));

    }
}
