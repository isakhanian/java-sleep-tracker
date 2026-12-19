package ru.yandex.practicum.sleeptracker;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class NightPeriods {
    static Stream<LocalDate> dates(List<SleepingSession> sessions) {
        if (sessions.isEmpty()) {
            return Stream.empty();
        }
        LocalDateTime first = sessions.stream().map(SleepingSession::getStart)
                .min(LocalDateTime::compareTo).get();
        LocalDateTime last = sessions.stream().map(SleepingSession::getEnd)
                .max(LocalDateTime::compareTo).get();

        LocalDate start = first.toLocalDate();
        if (!first.toLocalTime().isBefore(LocalTime.NOON)) {
            start = start.plusDays(1);
        }
        LocalDate end = last.minusNanos(1).toLocalDate();
        if (start.isAfter(end)) {
            return Stream.empty();
        }
        return start.datesUntil(end.plusDays(1));
    }

    static List<SleepingSession> sessionsForNight(List<SleepingSession> sessions, LocalDate date) {
        LocalDateTime nightStart = date.atStartOfDay();
        LocalDateTime nightEnd = date.atTime(6, 0);
        return sessions.stream()
                .filter(session -> session.getStart().isBefore(nightEnd)
                        && session.getEnd().isAfter(nightStart))
                .collect(Collectors.toList());
    }
}
