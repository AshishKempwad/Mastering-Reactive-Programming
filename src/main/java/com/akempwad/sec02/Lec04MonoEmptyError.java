package com.akempwad.sec02;

import com.akempwad.common.Util;
import reactor.core.publisher.Mono;

import java.util.concurrent.Flow;

public class Lec04MonoEmptyError {
    public static void main(String[] args) {
        getUsername(3).subscribe(Util.subscriber());

    }

    private static Mono<String> getUsername(int userId){
        return switch(userId){
            case 1 -> Mono.just("sam");
            case 2 -> Mono.empty();
            default -> Mono.error(new RuntimeException("invalid user id"));
        };
    }
}
