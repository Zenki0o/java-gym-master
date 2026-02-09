package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private final Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable;

    public Timetable() {
        timetable = new EnumMap<>(DayOfWeek.class);
        for (DayOfWeek day : DayOfWeek.values()) {
            timetable.put(day, new TreeMap<>());
        }
    }

    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();

        TreeMap<TimeOfDay, List<TrainingSession>> schedule = timetable.get(day);
        List<TrainingSession> sessions = schedule.computeIfAbsent(time, k -> new ArrayList<>());
        sessions.add(trainingSession);
    }

    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        TreeMap<TimeOfDay, List<TrainingSession>> schedule = timetable.get(dayOfWeek);

        if (schedule == null) return new ArrayList<>();

        List<TrainingSession> result = new ArrayList<>();
        for (List<TrainingSession> sessions : schedule.values()) {
            result.addAll(sessions);
        }
        return result;
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        TreeMap<TimeOfDay, List<TrainingSession>> schedule = timetable.get(dayOfWeek);

        if (schedule == null) return new ArrayList<>();
        return schedule.getOrDefault(timeOfDay, new ArrayList<>());
    }

    public List<Map<String, Object>> getCountByCoaches() {
        Map<Coach, Integer> coachSessionCount = new HashMap<>();

        for (DayOfWeek day : DayOfWeek.values()) {
            for (TrainingSession session : getTrainingSessionsForDay(day)) {
                Coach coach = session.getCoach();
                if (coach != null) {
                    coachSessionCount.merge(coach, 1, Integer::sum);
                }
            }
        }

        List<Map.Entry<Coach, Integer>> entries = new ArrayList<>(coachSessionCount.entrySet());

//        entries.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));
        ScoreComparator comparator = new ScoreComparator();
        entries.sort(comparator);

        List<Map<String, Object>> result = new ArrayList<>();
        for (Map.Entry<Coach, Integer> entry : entries) {
            Map<String, Object> item = new HashMap<>();
            item.put("couch", entry.getKey());
            item.put("score", entry.getValue());
            result.add(item);
        }

        return result;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        for (DayOfWeek day : DayOfWeek.values()) {
            result.append(day)
                    .append(": ")
                    .append(timetable.get(day))
                    .append("\n");
        }

        return result.toString().trim();
    }
}
