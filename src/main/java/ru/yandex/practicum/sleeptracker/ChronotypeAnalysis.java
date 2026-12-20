package ru.yandex.practicum.sleeptracker;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ChronotypeAnalysis implements Function<List<SleepingSession>, SleepAnalysisResult<Chronotype>> {
    @Override
    public SleepAnalysisResult<Chronotype> apply(List<SleepingSession> sessions) {
        Map<Chronotype, Long> counts = NightPeriods.dates(sessions)
                .map(date -> classifyNight(sessions, date))
                .filter(Objects::nonNull)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        long owls = counts.getOrDefault(Chronotype.OWL, 0L);
        long larks = counts.getOrDefault(Chronotype.LARK, 0L);
        long pigeons = counts.getOrDefault(Chronotype.PIGEON, 0L);

        Chronotype result = Chronotype.PIGEON;
        if (owls > larks && owls > pigeons) {
            result = Chronotype.OWL;
        } else if (larks > owls && larks > pigeons) {
            result = Chronotype.LARK;
        }
        return new SleepAnalysisResult<>("Хронотип пользователя", result);
    }

    private Chronotype classifyNight(List<SleepingSession> sessions, LocalDate date) {
        List<SleepingSession> nightSessions = NightPeriods.sessionsForNight(sessions, date);
        if (nightSessions.isEmpty()) {
            return null;
        }
        LocalDateTime start = nightSessions.stream().map(SleepingSession::getStart)
                .min(LocalDateTime::compareTo).get();
        LocalDateTime end = nightSessions.stream().map(SleepingSession::getEnd)
                .max(LocalDateTime::compareTo).get();

        if (start.isAfter(date.minusDays(1).atTime(23, 0)) && end.isAfter(date.atTime(9, 0))) {
            return Chronotype.OWL;
        }
        if (start.isBefore(date.minusDays(1).atTime(22, 0)) && end.isBefore(date.atTime(7, 0))) {
            return Chronotype.LARK;
        }
        return Chronotype.PIGEON;
    }
}
