package com.akempwad.sec03;

import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

import java.util.List;

import static reactor.core.publisher.Flux.fromIterable;

public class Lec11FluxDefer {

    private static final Logger log = LoggerFactory.getLogger(Lec11FluxDefer.class);
    public static void main(String[] args) {

        //This is eager execution, the getList method is called immediately.
        //Even without subscription the log will be printed.
        var list1 = getList();
        list1.subscribe(Util.subscriber());

//This is lazy execution, the getList method is called only when there is a subscription.
//Until then nothing is executed.
        Flux.defer(()->fromIterable(getList().toIterable()))
                .subscribe(Util.subscriber());
    }

    private static Flux<Integer> getList(){
        log.info("Testing defer");
        var list = List.of(1,2,3,4);
       return fromIterable(list);
    }
}
