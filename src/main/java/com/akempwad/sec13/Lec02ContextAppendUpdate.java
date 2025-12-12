package com.akempwad.sec13;

import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;
import reactor.util.context.Context;

public class Lec02ContextAppendUpdate {


    private static final Logger log = LoggerFactory.getLogger(Lec02ContextAppendUpdate.class);

    //Context is an immutable map. We can append additional info!
    public static void main(String[] args) {

        getWelcomeMessage()
                .contextWrite(ctx->ctx.delete("c"))   //Example of delete
                .contextWrite(Context.of("a,","b").put("c","d"))
                .contextWrite(Context.of("user","sam"))
                .subscribe(Util.subscriber());
    }

    private static void update(){
        getWelcomeMessage()
                .contextWrite(ctx->ctx.put("user",ctx.get("user").toString().toUpperCase())) //Example of update
                .contextWrite(Context.of("user","sam"))
                .subscribe(Util.subscriber());
    }

    private static void append(){
        getWelcomeMessage()
                .contextWrite(Context.of("a","b").put("c","d").put("e","f")) //Example of append
                .contextWrite(Context.of("user","sam"))
                .subscribe(Util.subscriber());
    }

    private static Mono<String> getWelcomeMessage(){
        return Mono.deferContextual(ctx->{
            log.info("{}",ctx);
            if(ctx.hasKey("user")){
                return Mono.just("Welcome {}".formatted(ctx.get("user").toString()));
            }
            return Mono.error(new RuntimeException("unauthenticated"));
        });
    }
}
