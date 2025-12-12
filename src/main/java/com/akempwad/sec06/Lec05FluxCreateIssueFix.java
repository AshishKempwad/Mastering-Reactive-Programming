package com.akempwad.sec06;

import com.akempwad.common.Util;
import com.akempwad.sec04.helper.NameGenerator;
import reactor.core.publisher.Flux;

public class Lec05FluxCreateIssueFix {

    public static void main(String[] args) {
        var generator = new NameGenerator();
        var flux = Flux.create(generator).share(); //by adding share we make it a hot publisher
        flux.subscribe(Util.subscriber("sam"));
        flux.subscribe(Util.subscriber("mike"));


        for(int i=0;i<10;i++){
            generator.generate();
        }
    }
}
