package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static ru.yandex.practicum.sleeptracker.SleepTestData.*;

public class SessionCountTest {
    @Test
    void countSessions() {
        assertEquals(3, new SessionCount().apply(sample()).getValue().intValue());
    }

    @Test
    void countEmptySessions() {
        assertEquals(0, new SessionCount().apply(List.of()).getValue().intValue());
    }
}
