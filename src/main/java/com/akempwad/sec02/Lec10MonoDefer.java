package com.akempwad.sec02;

import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

import java.util.List;

public class Lec10MonoDefer {
    private static final Logger log = LoggerFactory.getLogger(Lec10MonoDefer.class);

    public static void main(String[] args) {
        Mono.defer(()->createPublisher())
                .subscribe(Util.subscriber());//Publisher creation is deferred until subscription time.

    }

    private static Mono<Integer> createPublisher(){
        log.info("creating publisher");
        var list = List.of(1,2,3);
        Util.sleepSeconds(3);
        return Mono.fromSupplier(()->sum(list));   //using fromSupplier instead of just we are delaying the execution of sum method until subscription time.

    }

    private static int sum(List<Integer> list){
        log.info("find the sum of  {}",list);
        Util.sleepSeconds(3);
        return list.stream().mapToInt(a->a).sum();
    }
}
