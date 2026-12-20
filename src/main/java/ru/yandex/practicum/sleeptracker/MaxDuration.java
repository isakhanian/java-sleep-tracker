package ru.yandex.practicum.sleeptracker;

import java.util.List;
import java.util.function.Function;

public class MaxDuration implements Function<List<SleepingSession>, SleepAnalysisResult<Long>> {
    @Override
    public SleepAnalysisResult<Long> apply(List<SleepingSession> sessions) {
        Long value = sessions.stream().mapToLong(SleepingSession::getDurationMinutes).max().orElse(0);
        return new SleepAnalysisResult<>("Максимальная продолжительность (мин)", value);
    }
}
