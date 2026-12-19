package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SleepTrackerAppTest {
    private SleepingSession session(String start, String end, SleepQuality quality) {
        return new SleepingSession(LocalDateTime.parse(start), LocalDateTime.parse(end), quality);
    }

    private SleepingSession good(String start, String end) {
        return session(start, end, SleepQuality.GOOD);
    }

    private List<SleepingSession> sample() {
        return List.of(
                good("2025-10-01T22:00", "2025-10-02T06:00"),
                session("2025-10-02T14:00", "2025-10-02T15:00", SleepQuality.BAD),
                session("2025-10-02T23:00", "2025-10-03T07:00", SleepQuality.NORMAL)
        );
    }

    @Test
    void countSessions() {
        assertEquals(3, new SessionCount().apply(sample()).getValue().intValue());
    }

    @Test
    void countEmptySessions() {
        assertEquals(0, new SessionCount().apply(List.of()).getValue().intValue());
    }

    @Test
    void minimumDuration() {
        assertEquals(60L, new MinDuration().apply(sample()).getValue().longValue());
    }

    @Test
    void minimumEmpty() {
        assertEquals(0L, new MinDuration().apply(List.of()).getValue().longValue());
    }

    @Test
    void maximumDuration() {
        assertEquals(480L, new MaxDuration().apply(sample()).getValue().longValue());
    }

    @Test
    void maximumEmpty() {
        assertEquals(0L, new MaxDuration().apply(List.of()).getValue().longValue());
    }

    @Test
    void averageDuration() {
        assertEquals(340.0, new AverageDuration().apply(sample()).getValue().doubleValue(), 0.001);
    }

    @Test
    void averageEmpty() {
        assertEquals(0.0, new AverageDuration().apply(List.of()).getValue().doubleValue(), 0.001);
    }

    @Test
    void countBadSleep() {
        assertEquals(1L, new BadSleepCount().apply(sample()).getValue().longValue());
    }

    @Test
    void countNoBadSleep() {
        assertEquals(0L, new BadSleepCount().apply(List.of(
                good("2025-10-01T22:00", "2025-10-02T06:00"))).getValue().longValue());
    }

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

    @Test
    void readSleepLog() throws IOException {
        Path file = Files.createTempFile("sleep-test", ".txt");
        try {
            Files.writeString(file, "01.10.25 22:15;02.10.25 08:00;GOOD\n\n"
                    + "02.10.25 23:00;03.10.25 08:00;BAD\n", StandardCharsets.UTF_8);
            List<SleepingSession> sessions = new SleepLogReader().read(file);
            assertEquals(2, sessions.size());
            assertEquals(585L, sessions.get(0).getDurationMinutes());
            assertEquals(SleepQuality.BAD, sessions.get(1).getQuality());
        } finally {
            Files.deleteIfExists(file);
        }
    }

    @Test
    void rejectSessionWithEndBeforeStart() {
        assertThrows(IllegalArgumentException.class,
                () -> good("2025-10-01T22:00", "2025-10-01T21:00"));
    }
}
