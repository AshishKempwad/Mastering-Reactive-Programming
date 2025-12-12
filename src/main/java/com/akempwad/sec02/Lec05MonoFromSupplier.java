package com.akempwad.sec02;

import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

import java.util.List;

public class Lec05MonoFromSupplier {

    private static final Logger log = LoggerFactory.getLogger(Lec05MonoFromSupplier.class);

    public static void main(String[] args) {
        var list = List.of(1,2,3);
        Mono.fromSupplier(()->sum(list))
                .subscribe(Util.subscriber());   //Supplier is invoked only when there is a subscription
    }

    private static int sum(List<Integer> list){
        log.info("find the sum of  {}",list);
        return list.stream()
                .mapToInt(a->a)
                .sum();
    }
}
