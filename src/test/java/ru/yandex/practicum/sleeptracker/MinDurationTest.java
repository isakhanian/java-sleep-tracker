package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static ru.yandex.practicum.sleeptracker.SleepTestData.*;

public class MinDurationTest {
    @Test
    void minimumDuration() {
        assertEquals(60L, new MinDuration().apply(sample()).getValue().longValue());
    }

    @Test
    void minimumEmpty() {
        assertEquals(0L, new MinDuration().apply(List.of()).getValue().longValue());
    }
}
