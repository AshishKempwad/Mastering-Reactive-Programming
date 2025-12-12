package com.akempwad.sec12.assignment;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

public class SlackRoom {


    private static final Logger log = LoggerFactory.getLogger(SlackRoom.class);

    private final String name;
    private final Sinks.Many<SlackMessage> sink;
    private final Flux<SlackMessage> flux;

    public SlackRoom(String name, Boolean wantsToJoinWithOlderMessages) {
        this.name = name;
        if (wantsToJoinWithOlderMessages == true) {
            this.sink = Sinks.many().replay().all();
        }else {
            this.sink = Sinks.many().multicast().onBackpressureBuffer();
        }
        this.flux = sink.asFlux();
    }


    public void addMember(SlackMember slackMember) {
        log.info("{} joined the room: {}", slackMember.getName(), this.name);
        this.subscribeToRoomMessages(slackMember);
        slackMember.setMessageConsumer(msg -> postMessage(slackMember.getName(), msg));
    }

    private void subscribeToRoomMessages(SlackMember slackMember) {
        this.flux
                .filter(sm-> !sm.sender().equals(slackMember.getName()))
                .map(sm -> sm.formatForDelivery(slackMember.getName()))
                .subscribe(sm -> slackMember.receives(sm));
    }

    private void postMessage(String sender, String message) {
        this.sink.tryEmitNext(new SlackMessage(sender, message));
    }

}
