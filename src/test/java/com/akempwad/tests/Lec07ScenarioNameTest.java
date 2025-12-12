package com.akempwad.tests;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;
import reactor.test.StepVerifierOptions;

public class Lec07ScenarioNameTest {

    private Flux<Integer> getItems(){
        return Flux.range(1,3);
    }


    //This test is supposed to fail.
    //We are seeing how we can add options/as to the verifer to give me more detailed/custom errors
    @Test
    public void scenarioNameTest(){
        var options = StepVerifierOptions.create().scenarioName("1 to 3 items test");
        StepVerifier.create(getItems(),options)
                .expectNext(1)
                .as("first item should be 1")
                .expectNext(2,4)
                .as("then 2 snd 3 rd item should be 2 and 4")  //This is supposed to fail
                .expectComplete()
                .verify();
    }
}
