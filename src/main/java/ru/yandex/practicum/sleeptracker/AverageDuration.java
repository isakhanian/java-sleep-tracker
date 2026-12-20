package ru.yandex.practicum.sleeptracker;

import java.util.List;
import java.util.function.Function;

public class AverageDuration implements Function<List<SleepingSession>, SleepAnalysisResult<Double>> {
    @Override
    public SleepAnalysisResult<Double> apply(List<SleepingSession> sessions) {
        Double value = sessions.stream().mapToLong(SleepingSession::getDurationMinutes).average().orElse(0.0);
        return new SleepAnalysisResult<>("Средняя продолжительность (мин)", value);
    }
}
