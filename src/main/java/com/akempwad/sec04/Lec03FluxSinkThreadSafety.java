package com.akempwad.sec04;

import com.akempwad.common.Util;
import com.akempwad.sec04.helper.NameGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

import java.util.ArrayList;

public class Lec03FluxSinkThreadSafety {

    private static final Logger log = LoggerFactory.getLogger(Lec03FluxSinkThreadSafety.class);

    public static void main(String[] args) {
       // demo1();
        demo2();
    }

    //ArrayList is not thread safe
    private static void demo1(){
        var list = new ArrayList<>();
        Runnable runnable = () ->{
            for(int i=0;i<1000;i++){
                list.add(i);
            }
        };

        for(int i=0;i<10;i++){
            Thread.ofPlatform().start(runnable);
        }

        Util.sleepSeconds(3);
        log.info("list size: {}",list.size());
    }


    //ArrayList is not thread safe
    //FluxSink is thread safe, we get all the 10000 items safely into the list
    private static void demo2(){
        var list = new ArrayList<String>();
        var generator = new NameGenerator();
        var flux = Flux.create(generator);
        flux.subscribe((name)->{list.add(name);});

        Runnable runnable = () ->{
            for(int i=0;i<1000;i++){
                generator.generate();
            }
        };

        for(int i=0;i<10;i++){
            Thread.ofPlatform().start(runnable);
        }
        Util.sleepSeconds(3);
        log.info("list size: {}",list.size());

    }

}
