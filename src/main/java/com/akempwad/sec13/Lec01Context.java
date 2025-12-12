package com.akempwad.sec13;

import com.akempwad.common.Util;
import reactor.core.publisher.Mono;
import reactor.util.context.Context;

public class Lec01Context {

    public static void main(String[] args) {

        getWelcomeMessage()
                .contextWrite(Context.of("user", "sam"))
                .subscribe(Util.subscriber());
    }


    //It is more of the security thing. Additional header like payload
    //Only when the key is same we return else throw error
    //Context is immutable
    private static Mono<String> getWelcomeMessage() {
        return Mono.deferContextual(ctx -> {
            if (ctx.hasKey("user")) {
                return Mono.just("Welcome %s".formatted(ctx.get("user").toString()));
            }

            return Mono.error(new RuntimeException("unauthenticated"));
        });
    }
}
