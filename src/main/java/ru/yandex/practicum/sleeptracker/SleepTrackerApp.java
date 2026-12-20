package ru.yandex.practicum.sleeptracker;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.function.Function;

public class SleepTrackerApp {
    private static final List<Function<List<SleepingSession>, ? extends SleepAnalysisResult<?>>> FUNCTIONS =
            List.of(new SessionCount(), new MinDuration(), new MaxDuration(),
                    new AverageDuration(), new BadSleepCount(), new SleeplessNightsCount(),
                    new ChronotypeAnalysis());

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Укажите путь к файлу с логом сна");
            return;
        }
        try {
            List<SleepingSession> sessions = new SleepLogReader().read(Path.of(args[0]));
            FUNCTIONS.stream()
                    .map(function -> function.apply(sessions))
                    .forEach(result -> System.out.println(result.getDescription() + ": " + result.getValue()));
        } catch (IOException | UncheckedIOException e) {
            System.err.println("Не удалось прочитать файл: " + e.getMessage());
        } catch (IllegalArgumentException | DateTimeParseException e) {
            System.err.println("Ошибка в данных: " + e.getMessage());
        }
    }
}
