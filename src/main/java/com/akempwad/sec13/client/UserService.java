package com.akempwad.sec13.client;

import reactor.util.context.Context;

import java.util.Map;
import java.util.function.Function;

public class UserService {

    private static final Map<String,String> USER_CATEGORY = Map.of(
            "sam","standard",
            "mike","prime"
    );

    static Function<Context,Context> userCategoryContext(){
        return ctx->ctx.<String>getOrEmpty("user")
                .filter(x->USER_CATEGORY.containsKey(x))
                .map(x->USER_CATEGORY.get(x))
                .map(category->ctx.put("category",category))
                .orElse(Context.empty());

    }
}
