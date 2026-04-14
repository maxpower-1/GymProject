import java.util.*;
public class Timetable {
    private final Map<DayOfWeek, NavigableMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();
    public void addNewTrainingSession(TrainingSession session) {
        NavigableMap<TimeOfDay, List<TrainingSession>> day =
                timetable.computeIfAbsent(session.getDayOfWeek(),
                        d -> new TreeMap<>(Comparator
                                .comparingInt(TimeOfDay::getHours)
                                .thenComparingInt(TimeOfDay::getMinutes)));
        day.computeIfAbsent(session.getTimeOfDay(), t -> new ArrayList<>()).add(session);
    }
    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek day) {
        var map = timetable.get(day);
        if (map == null) return Collections.emptyList();
        List<TrainingSession> result = new ArrayList<>();
        for (var list : map.values()) result.addAll(list);
        return result;
    }
    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek day, TimeOfDay time) {
        var map = timetable.get(day);
        if (map == null) return Collections.emptyList();
        return map.getOrDefault(time, Collections.emptyList());
    }
    public List<CounterOfTrainings> getCountByCoaches() {
        Map<Coach, Integer> counter = new HashMap<>();
        for (var day : timetable.values()) {
            for (var list : day.values()) {
                for (var s : list) {
                    counter.merge(s.getCoach(), 1, Integer::sum);
                }
            }
        }
        List<CounterOfTrainings> result = new ArrayList<>();
        for (var e : counter.entrySet()) {
            result.add(new CounterOfTrainings(e.getKey(), e.getValue()));
        }
        Collections.sort(result);
        return result;
    }
}