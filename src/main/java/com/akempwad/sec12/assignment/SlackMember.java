package com.akempwad.sec12.assignment;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Consumer;

public class SlackMember {


    private static final Logger log = LoggerFactory.getLogger(SlackMember.class);

    private final String name;
    private Consumer<String> messageConsumer;

    public SlackMember(String name) {
        this.name = name;
    }

    public String getName(){
        return name;
    }

     void setMessageConsumer(Consumer<String> messageConsumer) {   //by Default methods are package private
        this.messageConsumer = messageConsumer;
    }

    public void says(String message){
        this.messageConsumer.accept(message);
    }

    public void receives(String message){
        log.info(message);
    }
}
