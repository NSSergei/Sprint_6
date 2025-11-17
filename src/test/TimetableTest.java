package test;
import group.*;
import time.*;
import main.*;
import train.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import java.util.TreeMap;

import static org.junit.jupiter.api.Assertions.*;



public class TimetableTest {
    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));


        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник вернулось одно занятие
        Assertions.assertEquals(1,timetable.getTodayTimeInfo(DayOfWeek.MONDAY).size());
        //Проверить, что за вторник не вернулось занятий
        Assertions.assertEquals(new TreeMap<>(),timetable.getTodayTimeInfo(DayOfWeek.TUESDAY),"нет расписания на " +
                "данный " +
                "день");

    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new  TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));
        TrainingSession thursdayAdultTrainingSession3 = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayAdultTrainingSession3);

        // Проверить, что за понедельник вернулось одно занятие
        Assertions.assertEquals(1,timetable.getTodayTimeInfo(DayOfWeek.MONDAY).size());

        // Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        TreeMap<TimeOfDay, List<TrainingSession>> thursdaySessions = timetable.getTodayTimeInfo(DayOfWeek.THURSDAY);
        List<TimeOfDay> actualTimes = new ArrayList<>(thursdaySessions.keySet());
        List<TimeOfDay> correctList = new ArrayList<>();
        correctList.add(new TimeOfDay(10,0));
        correctList.add(new TimeOfDay(13,0));
        correctList.add(new TimeOfDay(20,0));

        //System.out.println(actualTimes);
        //System.out.println(correctList);
        assertEquals(actualTimes,correctList);

        // Проверить, что за вторник не вернулось занятий
        Assertions.assertEquals(new TreeMap<>(),timetable.getTodayTimeInfo(DayOfWeek.TUESDAY));

    }
    @Test
    void testGetTrainingSessionsForDayMultipleSessionsIsEmpty() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new  TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));
        TrainingSession thursdayAdultTrainingSession3 = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayAdultTrainingSession3);
        // Проверить, что за понедельник вернулось одно занятие
        Assertions.assertEquals(1,timetable.getTodayTimeInfo(DayOfWeek.MONDAY).size());
    }

    @Test
    void testGetCountByCoaches() {
        //Тест на пустое расписание
        Timetable timetable1 = new Timetable();
        Map<Coach,Integer> coachIntegerMap1 = timetable1.getCountByCoaches();
        //assertTrue(coachIntegerMap1.isEmpty());
        System.out.println(coachIntegerMap1);


    }
    @Test
    void testGetCountByOneCoaches(){
        //Тест на одного тренера
        Timetable timetable = new Timetable();
        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        TrainingSession singleTrainingSession2 = new TrainingSession(group, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(23, 0));

        timetable.addNewTrainingSession(singleTrainingSession);
        timetable.addNewTrainingSession(singleTrainingSession2);

        Assertions.assertEquals(2,timetable.getCountByCoaches().get(coach));
    }
    @Test
    void testGetCountByTwoCoaches(){
        //Тест на двух тренеров
        Timetable timetable = new Timetable();
        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        Coach coach2 = new Coach("Петров", "Иван", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        TrainingSession singleTrainingSession2 = new TrainingSession(group, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(23, 0));

        TrainingSession singleTrainingSession3 = new TrainingSession(group, coach2,
                DayOfWeek.THURSDAY, new TimeOfDay(23, 0));

        timetable.addNewTrainingSession(singleTrainingSession);
        timetable.addNewTrainingSession(singleTrainingSession2);
        timetable.addNewTrainingSession(singleTrainingSession3);

        Assertions.assertEquals(2,timetable.getCountByCoaches().get(coach));
        Assertions.assertEquals(1,timetable.getCountByCoaches().get(coach2));
    }
}
