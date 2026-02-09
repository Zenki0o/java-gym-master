package ru.yandex.practicum.gym;

public class Main {
    public static void main(String[] args) {
        System.out.println("JavaJym Timetable: ");

        Timetable timetable = new Timetable();

        Group childGroup = new Group("Акробатика для детей", Age.CHILD, 60);
        Group adultGroup = new Group("Акробатика для взрослых", Age.ADULT, 90);
        Group sportGroup = new Group("Акробатика для профи", Age.ADULT, 120);

        Coach coach1 = new Coach("Васильев", "Николай", "Сергеевич");
        Coach coach2 = new Coach("Иванов", "Иван", "Иванович");
        Coach coach3 = new Coach("Иванов", "Николай", "Иванович");
        Coach coach4 = new Coach("Иванова", "Анна", "Ивановна");

        timetable.addNewTrainingSession(new TrainingSession(childGroup, coach1, DayOfWeek.MONDAY, new TimeOfDay(13, 0)));
        timetable.addNewTrainingSession(new TrainingSession(adultGroup, coach2, DayOfWeek.MONDAY, new TimeOfDay(13, 0)));
        timetable.addNewTrainingSession(new TrainingSession(sportGroup, coach3, DayOfWeek.MONDAY, new TimeOfDay(13, 0)));
        timetable.addNewTrainingSession(new TrainingSession(adultGroup, coach2, DayOfWeek.MONDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(adultGroup, coach2, DayOfWeek.MONDAY, new TimeOfDay(8, 0)));
        timetable.addNewTrainingSession(new TrainingSession(childGroup, coach1, DayOfWeek.WEDNESDAY, new TimeOfDay(13, 0)));
        timetable.addNewTrainingSession(new TrainingSession(adultGroup, coach2, DayOfWeek.THURSDAY, new TimeOfDay(20, 0)));
        timetable.addNewTrainingSession(new TrainingSession(childGroup, coach2, DayOfWeek.THURSDAY, new TimeOfDay(13, 0)));
        timetable.addNewTrainingSession(new TrainingSession(childGroup, coach3, DayOfWeek.MONDAY, new TimeOfDay(18, 0)));
        timetable.addNewTrainingSession(new TrainingSession(adultGroup, coach4, DayOfWeek.SATURDAY, new TimeOfDay(16, 0)));
        timetable.addNewTrainingSession(new TrainingSession(childGroup, coach4, DayOfWeek.SUNDAY, new TimeOfDay(13, 0)));
        timetable.addNewTrainingSession(new TrainingSession(adultGroup, coach4, DayOfWeek.THURSDAY, new TimeOfDay(13, 0)));
        timetable.addNewTrainingSession(new TrainingSession(childGroup, coach4, DayOfWeek.FRIDAY, new TimeOfDay(10, 0)));

        System.out.println(timetable);


        System.out.println("\ngetTrainingSessionsForDay");
        System.out.println(timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY));

        System.out.println("\ngetTrainingSessionsForDayAndTime");
        System.out.println(timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0)));

        System.out.println("\ngetCountByCoaches");
        System.out.println(timetable.getCountByCoaches());
    }
}
