package com.akempwad.sec09;
import com.akempwad.common.Util;
import reactor.core.publisher.Flux;

import java.time.Duration;

public class Lec07Zip {


    record Car(String body, String engine, String tyre){};

    public static void main(String[] args) {
        Flux.zip(getBody(),getEngine(),getTyre())
                .map(t->new Car(t.getT1(),t.getT2(),t.getT3()))
                .subscribe(Util.subscriber());

        Util.sleepSeconds(5);
    }

    private static Flux<String> getBody(){
        return Flux.range(1,5)
                .map(i->"body-"+i)
                .delayElements(Duration.ofMillis(100));
    }

    private static Flux<String> getEngine(){
        return Flux.range(1,3)
                .map(i->"engine-"+i)
                .delayElements(Duration.ofMillis(200));
    }

    private static Flux<String> getTyre(){
        return Flux.range(1,10)
                .map(i->"tyre-"+i)
                .delayElements(Duration.ofMillis(50));
    }
}
