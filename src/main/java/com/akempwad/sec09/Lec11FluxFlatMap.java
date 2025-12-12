package com.akempwad.sec09;

import com.akempwad.common.Util;
import com.akempwad.sec09.application.OrderService;
import com.akempwad.sec09.application.UserService;
import reactor.core.publisher.Flux;

public class Lec11FluxFlatMap {

    public static void main(String[] args) {
        UserService.getAllUsers()
                .flatMap(user-> OrderService.getUserOrders(user.id()))
                        .subscribe(Util.subscriber());

        Util.sleepSeconds(5);
    }
}
