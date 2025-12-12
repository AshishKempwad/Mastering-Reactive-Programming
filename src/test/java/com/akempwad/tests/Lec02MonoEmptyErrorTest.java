package com.akempwad.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

public class Lec02MonoEmptyErrorTest {

    private static Mono<String> getUsername(int userId) {
        return switch (userId) {
            case 1 -> Mono.just("sam");
            case 2 -> Mono.empty();
            default -> Mono.error(new RuntimeException("invalid input"));
        };
    }

    @Test
    public void userTest() {
        StepVerifier.create(getUsername(1))
                .expectNext("sam")
                .expectComplete()
                .verify();
    }

    @Test
    public void userEmptyTest() {
        StepVerifier.create(getUsername(2))
                .expectComplete()
                .verify();
    }

    //Testing for error
    @Test
    public void userErrorTest1() {
        StepVerifier.create(getUsername(3))
                .expectError()
                .verify();
    }

    //Testing for specific error
    @Test
    public void userErrorTest2() {
        StepVerifier.create(getUsername(3))
                .expectError(RuntimeException.class)
                .verify();
    }


    //Testing for actual specific error message
    @Test
    public void userErrorTest3() {
        StepVerifier.create(getUsername(3))
                .expectErrorMessage("invalid input")
                .verify();
    }

    //Testing for specific error and specific error message
    @Test
    public void userErrorTest4(){
        StepVerifier.create(getUsername(3))
                .consumeErrorWith(ex->{
                    Assertions.assertEquals(RuntimeException.class,ex.getClass());
                    Assertions.assertEquals("invalid input",ex.getMessage());
                })
                .verify();
    }
}
