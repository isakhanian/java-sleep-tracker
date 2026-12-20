package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static ru.yandex.practicum.sleeptracker.SleepTestData.*;

public class SleeplessNightsCountTest {
    @Test
    void allNightsSlept() {
        assertEquals(0L, new SleeplessNightsCount().apply(sample()).getValue().longValue());
    }

    @Test
    void nightWithoutSleepAcrossMonth() {
        List<SleepingSession> sessions = List.of(
                good("2025-10-30T23:00", "2025-10-31T07:00"),
                good("2025-11-01T23:00", "2025-11-02T07:00"));
        assertEquals(1L, new SleeplessNightsCount().apply(sessions).getValue().longValue());
    }

    @Test
    void firstSessionAfterMidnightCountsAsNightSleep() {
        List<SleepingSession> sessions = List.of(
                good("2025-10-01T02:00", "2025-10-01T07:00"));
        assertEquals(0L, new SleeplessNightsCount().apply(sessions).getValue().longValue());
    }

    @Test
    void morningSleepAfterSixDoesNotCount() {
        List<SleepingSession> sessions = List.of(
                good("2025-10-01T06:00", "2025-10-01T11:00"));
        assertEquals(1L, new SleeplessNightsCount().apply(sessions).getValue().longValue());
    }

    @Test
    void twoSessionsInOneNightCountOnce() {
        List<SleepingSession> sessions = List.of(
                good("2025-10-01T23:00", "2025-10-02T02:00"),
                good("2025-10-02T03:00", "2025-10-02T05:00"));
        assertEquals(0L, new SleeplessNightsCount().apply(sessions).getValue().longValue());
    }

    @Test
    void daytimeSessionAfterNoonDoesNotCreateNight() {
        List<SleepingSession> sessions = List.of(
                good("2025-10-01T14:00", "2025-10-01T15:00"));
        assertEquals(0L, new SleeplessNightsCount().apply(sessions).getValue().longValue());
    }

    @Test
    void sleepEndingAtMidnightDoesNotOverlapNight() {
        List<SleepingSession> sessions = List.of(
                good("2025-10-01T23:00", "2025-10-02T00:00"),
                good("2025-10-02T07:00", "2025-10-02T08:00"));
        assertEquals(1L, new SleeplessNightsCount().apply(sessions).getValue().longValue());
    }

    @Test
    void emptyLogHasNoSleeplessNights() {
        assertEquals(0L, new SleeplessNightsCount().apply(List.of()).getValue().longValue());
    }
}
