package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SleepLogReaderTest {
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
}
