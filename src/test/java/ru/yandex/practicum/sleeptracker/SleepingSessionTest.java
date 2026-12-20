package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;
import static ru.yandex.practicum.sleeptracker.SleepTestData.*;

public class SleepingSessionTest {
    @Test
    void rejectSessionWithEndBeforeStart() {
        assertThrows(IllegalArgumentException.class,
                () -> good("2025-10-01T22:00", "2025-10-01T21:00"));
    }
}
