package com.example.backend.util;

import java.time.Duration;
import java.time.LocalDateTime;

public final class TimeDurationUtil {

    private TimeDurationUtil() {
    }

    public static String calculateDuration(LocalDateTime loginTime, LocalDateTime logoutTime) {
        Duration duration = Duration.between(loginTime, logoutTime);
        long totalSeconds = Math.max(duration.getSeconds(), 0);

        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;

        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }
}
