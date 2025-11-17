package main;

import com.sun.source.tree.Tree;
import group.Age;
import group.Coach;
import group.Group;
import time.*;
import train.*;

import java.util.*;


public class Timetable {

    private final Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> table = new HashMap<>();

    public TreeMap<TimeOfDay, List<TrainingSession>> getTodayTimeInfo(DayOfWeek today) {
        //должен будет выести расписание на сегодня
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
        if (table.containsKey(today)) {
            return table.get(today);

        } else {
            return new TreeMap<>();
        }
    }

    public TreeMap<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        //Получение всех тренировок, начинающихся в конкретное время, за конкретный день недели.
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
        TreeMap<TimeOfDay,List<TrainingSession>> daySchedule = new TreeMap<>();
        if (table.get(dayOfWeek) == null) {
            return new TreeMap<>();
        }
        daySchedule.put(timeOfDay,table.get(dayOfWeek).get(timeOfDay));
        return daySchedule;
    }


    public void addNewTrainingSession(TrainingSession trainingSession) {
        //Добавление новой тренировки в расписание.
        DayOfWeek dayOfWeek = trainingSession.getDayOfWeek();
        TimeOfDay timeOfDay = trainingSession.getTimeOfDay();

        if(!table.containsKey(dayOfWeek)){
            table.put(dayOfWeek,new TreeMap<>());
        }

        TreeMap<TimeOfDay, List<TrainingSession>> day = table.get(dayOfWeek);

        if(!day.containsKey(timeOfDay)){
            day.put(timeOfDay,new ArrayList<>());
        }

        List<TrainingSession> sessions = day.get(timeOfDay);
        if(!sessions.contains(trainingSession)){
            sessions.add(trainingSession);
        }
    }


    public  Map<Coach, Integer> getCountByCoaches() {
        Map<Coach, Integer> coachCountMap = new HashMap<>();
        for (DayOfWeek day : table.keySet()) {
            TreeMap<TimeOfDay, List<TrainingSession>> schedule = table.get(day);
            if (schedule != null) {
                for (TimeOfDay time : schedule.keySet()) {
                    List<TrainingSession> sessions = schedule.get(time);
                    for (TrainingSession session : sessions) {
                        Coach coachSurname = session.getCoach();
                        coachCountMap.put(coachSurname, coachCountMap.getOrDefault(coachSurname, 0) + 1);
                    }
                }
            }
        }
        return coachCountMap;
    }

    static class CounterOfTrainings{
        private Coach coach;
        private int count;

        public CounterOfTrainings(Coach coach, int count) {
            this.coach = coach;
            this.count = count;
        }

        public int getCount() {
            return this.count;
        }

        @Override
        public String toString() {
            return "CounterOfTrainings{" +
                    "coach=" + coach +
                    ", count=" + count +
                    '}';
        }
    }

    public static List<CounterOfTrainings> convertAndSort(Map<Coach, Integer> coachCountMap) {
        List<CounterOfTrainings> list = new ArrayList<>();
        for (Map.Entry<Coach, Integer> entry : coachCountMap.entrySet()) {
            list.add(new CounterOfTrainings(entry.getKey(), entry.getValue()));
        }
        list.sort(Comparator.comparingInt(CounterOfTrainings::getCount).reversed());
        return list;
    }

    @Override
    public String toString() {
        return "Timetable{" +
                "table=" + table +
                '}';
    }

}



