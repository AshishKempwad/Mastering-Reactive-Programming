package com.akempwad.sec03;

import com.akempwad.common.Util;
import reactor.core.publisher.Flux;

public class Lec02MultipleSubscribers {

    public static void main(String[] args) {
        var flux = Flux.just(1,2,3,4,5);

        flux.filter(i->i%2==0)
                .subscribe(Util.subscriber("sub1"));

        flux.map(a->a*a)
                .subscribe(Util.subscriber("sub2"));

    }
}
