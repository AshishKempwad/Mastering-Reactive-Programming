package com.akempwad.sec02;

import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

public class Lec09PublisherCreateVsExecution {
    private static final Logger log = LoggerFactory.getLogger(Lec09PublisherCreateVsExecution.class);

    public static void main(String[] args) {
           getName()
                   .subscribe(Util.subscriber());
    }

    private static Mono<String> getName(){
        log.info("entered the method");
        return Mono.fromSupplier(()->{   //Supplier is lazy hence great in reactive programming
            log.info("generating name");
            Util.sleepSeconds(5);
            return Util.getFaker().name().firstName();
        });
    }

}
