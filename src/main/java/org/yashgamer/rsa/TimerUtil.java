package org.yashgamer.rsa;

import java.time.Duration;
import java.time.Instant;

public class TimerUtil {

    private Instant startTime;
    private Duration duration;

    public void start() {
        startTime = Instant.now();
    }

    public void stop() {
        Instant endTime = Instant.now();
        duration = Duration.between(startTime, endTime);
    }

    @Override
    public String toString() {
        if (duration == null) {
            return "Timer not stopped.";
        }
        double seconds = duration.toNanos() / 1_000_000_000.0;
        return seconds + " seconds";
    }
}
