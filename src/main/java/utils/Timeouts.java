package utils;

import java.time.Duration;

public class Timeouts {
    public static final Duration MINI = Duration.ofSeconds(2);
    public static final Duration SHORT = Duration.ofSeconds(5);
    public static final Duration DEFAULT = Duration.ofSeconds(15);
    public static final Duration LONG = Duration.ofSeconds(30);
    public static final Duration EXTREME = Duration.ofMinutes(2);
}
