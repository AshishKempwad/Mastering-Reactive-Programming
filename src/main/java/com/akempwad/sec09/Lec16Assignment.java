package com.akempwad.sec09;
import com.akempwad.common.Util;
import com.akempwad.sec09.application.*;
import reactor.core.publisher.Mono;

import java.util.List;

public class Lec16Assignment {

    record UserInformation(Integer userId, String username, Integer balance, List<Order> orders){}

    public static void main(String[] args) {
        UserService.getAllUsers()
                .flatMap(user->getUserInformation(user))
                .subscribe(Util.subscriber());

        Util.sleepSeconds(5);
    }

    private static Mono<UserInformation> getUserInformation(User user){
        return Mono.zip(
                PaymentService.getUserBalance(user.id()),
                OrderService.getUserOrders(user.id()).collectList()
        ).map(t->new UserInformation(user.id(),user.username(),t.getT1(),t.getT2()));
    }

}
