package com.akempwad.sec08;

import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;
import reactor.util.concurrent.Queues;

public class Lec01BackPressureHandling {


    private static final Logger log = LoggerFactory.getLogger(Lec01BackPressureHandling.class);

    public static void main(String[] args) {

        //  System.setProperty("reactor.bufferSize.small", "20"); Default is 256
        var producer = Flux.generate(() -> 1,
                        (state, sink) -> {
                            log.info("generating {} ", state);
                            sink.next(state);
                            return ++state;
                        }

                ).cast(Integer.class)
                .subscribeOn(Schedulers.parallel());

        producer
                .publishOn(Schedulers.boundedElastic())
                .map(m -> timeConsumingTask(m))
                .subscribe(Util.subscriber());

        Util.sleepSeconds(60);
    }

    /*Below is a time-consuming task at the subscriber's side.
    Reactor Framework automatically handles the backpressure. When sub is slow/not able to consume the items,
    pub slows down or stops producing the items until sub catches and consumes at least 75% of the items from the queue.
    This is all done internally via the reactor. By default, pub produces 256 items and stops if sub is not able to consume that.
    We can change this queue size to anything above 16, so if we set it to 16, it willl stop after producing 16 items
    if sub is not consuming it as the same pace.

    The default config can be changed by - System.setProperty("reactor.bufferSize.small", "256")
    It is under reactor.util.concurrent package.

    * */

    private static int timeConsumingTask(int i) {
        Util.sleepSeconds(1);
        return i;
    }
}
