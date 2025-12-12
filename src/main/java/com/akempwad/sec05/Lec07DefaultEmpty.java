package com.akempwad.sec05;

import com.akempwad.common.Util;
import reactor.core.publisher.Mono;

public class Lec07DefaultEmpty {


    //This operator is also for some kind of error handling
    //When we get empty or something, we can have some default logic
    public static void main(String[] args) {
        Mono.empty()
                .defaultIfEmpty("fallback")
                .subscribe(Util.subscriber());
    }
}
