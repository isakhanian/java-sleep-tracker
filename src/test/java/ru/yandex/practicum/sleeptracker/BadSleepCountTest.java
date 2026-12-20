package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static ru.yandex.practicum.sleeptracker.SleepTestData.*;

public class BadSleepCountTest {
    @Test
    void countBadSleep() {
        assertEquals(1L, new BadSleepCount().apply(sample()).getValue().longValue());
    }

    @Test
    void countNoBadSleep() {
        assertEquals(0L, new BadSleepCount().apply(List.of(
                good("2025-10-01T22:00", "2025-10-02T06:00"))).getValue().longValue());
    }
}
