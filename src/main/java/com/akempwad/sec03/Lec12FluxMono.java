package com.akempwad.sec03;

import com.akempwad.common.Util;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class Lec12FluxMono {
    public static void main(String[] args) {
        //Converting Mono to Flux - Flux.from is used to convert Mono to Flux
        var mono = getUserName(1);
        saveFlux(Flux.from(mono));

        //Converting Flux to Mono - Mono.from is used to convert Flux to Mono
        var flux = Flux.range(1,10);
        saveMono(Mono.from(flux));

    }

    private static Mono<String> getUserName(int userId){
        return switch (userId){
            case 1 -> Mono.just("sam");
            case 2 -> Mono.empty();
            default-> Mono.error(new RuntimeException("invalid input"));
        };
    }

    private static void saveFlux(Flux<String> flux){
        flux.subscribe(Util.subscriber());
    }

    private static void saveMono(Mono<Integer> mono){
        mono.subscribe(Util.subscriber());
    }
}
