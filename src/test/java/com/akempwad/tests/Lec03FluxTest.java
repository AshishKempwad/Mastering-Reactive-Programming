package com.akempwad.tests;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

public class Lec03FluxTest {

    private Flux<Integer> getItems(){
        return Flux.just(1,2,3)
                .log();
    }

    //Testing for all items to verify that we are receiving all the items
    @Test
    public void fluxTest1(){
        StepVerifier.create(getItems())
                .expectNext(1,2,3)
                .expectComplete()
                .verify();
    }

    //Testing for just 1 item
    @Test
    public void fluxTest2(){
        StepVerifier.create(getItems(),1)
                .expectNext(1)
                .thenCancel()
                .verify();
    }
}
