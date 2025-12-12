package com.akempwad.tests;

import com.akempwad.common.Util;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

public class Lec04RangeTest {

    private Flux<Integer> getItems() {
        return Flux.range(1, 50);
    }

    private Flux<Integer> getRandomItems() {
        return Flux.range(1, 50)
                .map(i -> Util.getFaker().random().nextInt(0, 100));
    }

    @Test
    public void rangeTest1() {
        StepVerifier.create(getItems())
                .expectNext(1, 2, 3) //It means fetch first 3 items and compare and then keep doing on next for 47 remaining items
                .expectNextCount(47)
                .expectComplete()
                .verify();
    }

    //We are just testing that we receive 1,2,3 then skip 22 items
    //Then we are getting 26,27,28
    //And again skip 22 items and expect complete as we have by then consumed 50 items
    @Test
    public void rangeTest2() {
        StepVerifier.create(getItems())
                .expectNext(1, 2, 3)
                .expectNextCount(22)
                .expectNext(26, 27, 28)
                .expectNextCount(22)
                .expectComplete()
                .verify();
    }

    //When we are getting random values - that is we are not aware of the order of items being received
    //We use expectNextMatches to match with  certain condition rather than matching the exact value
    //And we would do that for all the items/no of items - hence expectNextCount 49
    @Test
    public void rangeTest3() {
        StepVerifier.create(getRandomItems())
                .expectNextMatches(i -> i > 0 && i < 100)
                .expectNextCount(49)
                .expectComplete()
                .verify();
    }


    //When we don't know the items as well as the count of items.
    //We just verify all the incoming items with certain condition
    @Test
    public void rangeTest4(){
        StepVerifier.create(getRandomItems())
                .thenConsumeWhile(i -> i > 0 & i< 100)
                .expectComplete()
                .verify();
    }


}
