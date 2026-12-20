package ru.yandex.practicum.sleeptracker;

import java.time.LocalDateTime;
import java.util.List;

final class SleepTestData {
    private SleepTestData() {
    }

    static SleepingSession session(String start, String end, SleepQuality quality) {
        return new SleepingSession(LocalDateTime.parse(start), LocalDateTime.parse(end), quality);
    }

    static SleepingSession good(String start, String end) {
        return session(start, end, SleepQuality.GOOD);
    }

    static List<SleepingSession> sample() {
        return List.of(
                good("2025-10-01T22:00", "2025-10-02T06:00"),
                session("2025-10-02T14:00", "2025-10-02T15:00", SleepQuality.BAD),
                session("2025-10-02T23:00", "2025-10-03T07:00", SleepQuality.NORMAL)
        );
    }
}
