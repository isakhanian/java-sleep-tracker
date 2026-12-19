package ru.yandex.practicum.sleeptracker;

import java.util.List;
import java.util.function.Function;

public class SleeplessNightsCount implements Function<List<SleepingSession>, SleepAnalysisResult<Long>> {
    @Override
    public SleepAnalysisResult<Long> apply(List<SleepingSession> sessions) {
        long count = NightPeriods.dates(sessions)
                .filter(date -> NightPeriods.sessionsForNight(sessions, date).isEmpty())
                .count();
        return new SleepAnalysisResult<>("Количество бессонных ночей", count);
    }
}
