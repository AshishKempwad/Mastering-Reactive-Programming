package com.akempwad.sec05;

import com.akempwad.common.Util;
import reactor.core.publisher.Flux;

/*
Problem Statement:
If its 1 => emit -2
If its 4 => do not send
If its 7 => send error
Else => emit the same number
* */
public class Lec01Handle {
    public static void main(String[] args) {
         Flux.range(1,10)
                 .filter(i->i!=7)
                .handle((item,sink)->{
                    switch (item){
                        case 1 -> sink.next(-2);
                        case 4 -> {}
                        case 7 -> sink.error(new RuntimeException("oops"));
                        default -> sink.next(item);
                    }
                }).subscribe(Util.subscriber());
    }
}
