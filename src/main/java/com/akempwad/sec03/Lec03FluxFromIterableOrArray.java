package com.akempwad.sec03;

import com.akempwad.common.Util;
import reactor.core.publisher.Flux;

import java.util.List;

public class Lec03FluxFromIterableOrArray {
    public static void main(String[] args) {
        var list = List.of("a","b","c","d");
        Flux.just(list)
                .subscribe(Util.subscriber());

        var list1 = List.of("a","b","c","d");
        Flux.fromIterable(list)
                .subscribe(Util.subscriber());

        Integer[] arr = {1,2,3,4,5};
        Flux.fromArray(arr)
                .subscribe(Util.subscriber());

    }
}
