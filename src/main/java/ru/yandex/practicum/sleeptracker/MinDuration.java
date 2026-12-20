package ru.yandex.practicum.sleeptracker;

import java.util.List;
import java.util.function.Function;

public class MinDuration implements Function<List<SleepingSession>, SleepAnalysisResult<Long>> {
    @Override
    public SleepAnalysisResult<Long> apply(List<SleepingSession> sessions) {
        Long value = sessions.stream().mapToLong(SleepingSession::getDurationMinutes).min().orElse(0);
        return new SleepAnalysisResult<>("Минимальная продолжительность (мин)", value);
    }
}
