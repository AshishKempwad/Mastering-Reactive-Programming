package com.akempwad.sec09;

import com.akempwad.common.Util;
import com.akempwad.sec09.application.OrderService;
import com.akempwad.sec09.application.UserService;

public class Lec10MonoFlatMapMany {

    public static void main(String[] args) {
        UserService.getUserId("mike")
                .flatMapMany(userId -> OrderService.getUserOrders(userId))
                .subscribe(Util.subscriber());

        Util.sleepSeconds(3);
    }
}
