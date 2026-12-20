package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static ru.yandex.practicum.sleeptracker.SleepTestData.*;

public class MaxDurationTest {
    @Test
    void maximumDuration() {
        assertEquals(480L, new MaxDuration().apply(sample()).getValue().longValue());
    }

    @Test
    void maximumEmpty() {
        assertEquals(0L, new MaxDuration().apply(List.of()).getValue().longValue());
    }
}
