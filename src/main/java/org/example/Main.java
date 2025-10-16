package org.example;


import org.example.oop.Managers.AlarmManager;
import org.example.oop.Managers.AlarmManagerInterface;
import org.example.oop.Models.AlarmInterface;
import org.example.oop.Models.RepeatingAlarm;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        AlarmManagerInterface alarmManager = new AlarmManager();
        alarmManager.addAlarm(LocalTime.of(8, 0), true, "Птички поют", "Утренний будильник");
        alarmManager.addAlarm(LocalTime.of(10, 0), true, "Птички стрекочут", "Поесть будильник", Set.of(DayOfWeek.SATURDAY, DayOfWeek.SUNDAY));
        List<AlarmInterface> listAlarms = alarmManager.getAllAlarms();
        System.out.println("Создано будильников: " + listAlarms.size());
        for (AlarmInterface alarm : listAlarms) {
            System.out.println(alarm.getDisplayName() + " " + alarm.getTime() + " " + alarm.getMelody() + " ");
            if (alarm instanceof RepeatingAlarm regular) {
                System.out.println("Повторы: " + regular.getRepeatDays());
            }
            System.out.println();
        }
        System.out.println("Библиотека не плоха");
    }
}