package com.akempwad.sec09;

import com.akempwad.common.Util;
import reactor.core.publisher.Flux;

import java.time.Duration;

public class Lec14CollectList {

    public static void main(String[] args) {
        Flux.range(1,10)
                .collectList() //It converts Flux into a Mono<List<int>>
                .subscribe(Util.subscriber());
    }
}
