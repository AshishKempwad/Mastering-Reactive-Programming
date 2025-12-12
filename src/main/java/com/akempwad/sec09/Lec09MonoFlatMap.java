package com.akempwad.sec09;

import com.akempwad.common.Util;
import com.akempwad.sec09.application.PaymentService;
import com.akempwad.sec09.application.UserService;

public class Lec09MonoFlatMap {

    /* We have userName, we need to get the account balance
    * */

    public static void main(String[] args) {
        UserService.getUserId("sam")
                .flatMap(userId-> PaymentService.getUserBalance(userId))
                .subscribe(Util.subscriber());
    }
}
