package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static ru.yandex.practicum.sleeptracker.SleepTestData.*;

public class ChronotypeAnalysisTest {
    @Test
    void owlChronotype() {
        List<SleepingSession> sessions = List.of(
                good("2025-10-01T23:30", "2025-10-02T09:30"),
                good("2025-10-02T13:00", "2025-10-02T14:00"),
                good("2025-10-02T23:45", "2025-10-03T10:00"));
        assertEquals(Chronotype.OWL, new ChronotypeAnalysis().apply(sessions).getValue());
    }

    @Test
    void larkChronotype() {
        List<SleepingSession> sessions = List.of(
                good("2025-10-01T21:00", "2025-10-02T06:00"));
        assertEquals(Chronotype.LARK, new ChronotypeAnalysis().apply(sessions).getValue());
    }

    @Test
    void pigeonChronotypeAtThreshold() {
        List<SleepingSession> sessions = List.of(
                good("2025-10-01T23:00", "2025-10-02T09:30"));
        assertEquals(Chronotype.PIGEON, new ChronotypeAnalysis().apply(sessions).getValue());
    }

    @Test
    void chronotypeTieIsPigeon() {
        List<SleepingSession> sessions = List.of(
                good("2025-10-01T23:30", "2025-10-02T09:30"),
                good("2025-10-02T21:30", "2025-10-03T06:30"));
        assertEquals(Chronotype.PIGEON, new ChronotypeAnalysis().apply(sessions).getValue());
    }

    @Test
    void sleepAfterMidnightCanBeOwl() {
        List<SleepingSession> sessions = List.of(
                good("2025-10-01T01:00", "2025-10-01T10:00"));
        assertEquals(Chronotype.OWL, new ChronotypeAnalysis().apply(sessions).getValue());
    }

    @Test
    void chronotypeWithoutNightSleepIsPigeon() {
        List<SleepingSession> sessions = List.of(
                good("2025-10-01T13:00", "2025-10-01T14:00"));
        assertEquals(Chronotype.PIGEON, new ChronotypeAnalysis().apply(sessions).getValue());
    }

    @Test
    void splitNightUsesFirstStartAndLastEnd() {
        List<SleepingSession> sessions = List.of(
                good("2025-10-01T21:00", "2025-10-02T02:00"),
                good("2025-10-02T03:00", "2025-10-02T06:30"));
        assertEquals(Chronotype.LARK, new ChronotypeAnalysis().apply(sessions).getValue());
    }
}
