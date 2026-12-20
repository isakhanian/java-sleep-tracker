package ru.yandex.practicum.sleeptracker;

import java.util.List;
import java.util.function.Function;

public class BadSleepCount implements Function<List<SleepingSession>, SleepAnalysisResult<Long>> {
    @Override
    public SleepAnalysisResult<Long> apply(List<SleepingSession> sessions) {
        Long value = sessions.stream().filter(session -> session.getQuality() == SleepQuality.BAD).count();
        return new SleepAnalysisResult<>("Количество сессий с плохим качеством сна", value);
    }
}
