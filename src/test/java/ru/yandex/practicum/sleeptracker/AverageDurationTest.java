package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static ru.yandex.practicum.sleeptracker.SleepTestData.*;

public class AverageDurationTest {
    @Test
    void averageDuration() {
        assertEquals(340.0, new AverageDuration().apply(sample()).getValue(), 0.001);
    }

    @Test
    void averageEmpty() {
        assertEquals(0.0, new AverageDuration().apply(List.of()).getValue(), 0.001);
    }
}
