import java.util.*;

public class Main {

    public static void main(String[] args) {

        Timetable t = new Timetable();
        seedData(t);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== GYM MASTER MENU ===");
            System.out.println("1. Показать расписание на день");
            System.out.println("2. Показать тренировки по дню и времени");
            System.out.println("3. Добавить тренировку");
            System.out.println("4. Получить тренировки в конкретное время за день");
            System.out.println("5. Показать расписание на неделю");
            System.out.println("0. Выход");
            System.out.print("Выбор: ");

            int choice = readInt(scanner);

            switch (choice) {
                case 1 -> showDay(t, scanner);
                case 2 -> showByDayAndTime(t, scanner);
                case 3 -> addSession(t, scanner);
                case 4 -> showByDayAndTime(t, scanner);
                case 5 -> showWeekSchedule(t);
                case 0 -> {
                    System.out.println("Выход...");
                    return;
                }
                default -> System.out.println("Неверный ввод");
            }
        }
    }

    // ---------- Безопасное чтение числа ----------
    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("Введите число!");
            scanner.next();
        }
        return scanner.nextInt();
    }

    // ---------- Безопасный ввод дня ----------
    private static DayOfWeek readDay(Scanner scanner) {
        while (true) {
            try {
                System.out.print("Введите день (MONDAY...SUNDAY): ");
                return DayOfWeek.valueOf(scanner.next().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка! Неверный день недели.");
            }
        }
    }

    // ---------- Безопасный ввод возраста ----------
    private static Age readAge(Scanner scanner) {
        while (true) {
            System.out.println("Выберите возраст:");
            System.out.println("1 - CHILD");
            System.out.println("2 - ADULT");

            int choice = readInt(scanner);

            if (choice == 1) return Age.CHILD;
            if (choice == 2) return Age.ADULT;

            System.out.println("Ошибка! Введите 1 или 2");
        }
    }

    //  Безопасный ввод времени
    private static TimeOfDay readTime(Scanner scanner) {
        int h, m;

        while (true) {
            System.out.print("Часы (0-23): ");
            h = readInt(scanner);

            if (h >= 0 && h <= 23) break;
            System.out.println("Ошибка! Часы от 0 до 23");
        }

        while (true) {
            System.out.print("Минуты (0-59): ");
            m = readInt(scanner);

            if (m >= 0 && m <= 59) break;
            System.out.println("Ошибка! Минуты от 0 до 59");
        }

        return new TimeOfDay(h, m);
    }

    //  1. День
    private static void showDay(Timetable t, Scanner scanner) {
        DayOfWeek day = readDay(scanner);

        List<TrainingSession> sessions = t.getTrainingSessionsForDay(day);

        if (sessions.isEmpty()) {
            System.out.println("Нет тренировок");
        } else {
            sessions.forEach(System.out::println);
        }
    }
// 2 и 4
    private static void showByDayAndTime(Timetable t, Scanner scanner) {
        DayOfWeek day = readDay(scanner);
        TimeOfDay time = readTime(scanner);

        List<TrainingSession> sessions =
                t.getTrainingSessionsForDayAndTime(day, time);

        if (sessions.isEmpty()) {
            System.out.println("Нет тренировок");
        } else {
            sessions.forEach(System.out::println);
        }
    }

    //  3. Добавление
    private static void addSession(Timetable t, Scanner scanner) {

        System.out.print("Название группы: ");
        String title = scanner.next();

        Age age = readAge(scanner);

        System.out.print("Длительность: ");
        int duration = readInt(scanner);

        Group group = new Group(title, age, duration);

        System.out.print("Фамилия тренера: ");
        String surname = scanner.next();

        Coach coach = new Coach(surname, "", "");

        DayOfWeek day = readDay(scanner);
        TimeOfDay time = readTime(scanner);

        t.addNewTrainingSession(
                new TrainingSession(group, coach, day, time)
        );

        System.out.println("Добавлено!");
    }

    //  5
    private static void showWeekSchedule(Timetable t) {

        for (DayOfWeek day : DayOfWeek.values()) {

            System.out.println("\n=== " + day + " ===");

            List<TrainingSession> sessions = t.getTrainingSessionsForDay(day);

            if (sessions.isEmpty()) {
                System.out.println("Нет тренировок");
            } else {
                sessions.forEach(System.out::println);
            }
        }
    }

    //   данные
    private static void seedData(Timetable t) {

        Coach shmotkov = new Coach("Шмотков", "В.В.", "");
        Coach tikhomirov = new Coach("Тихомиров", "А.Е.", "");
        Coach mironov = new Coach("Миронов", "Ю.Б.", "");
        Coach semenov = new Coach("Семёнов", "В.К.", "");
        Coach belyaev = new Coach("Беляев", "Е.В.", "");
        Coach uksusov = new Coach("Уксусов", "Н.А.", "");
        Coach morev = new Coach("Морев", "Е.В.", "");
        Coach strashnaya = new Coach("Страшная", "А.С.", "");
        Coach veselov = new Coach("Веселов", "С.А.", "");
        Coach smirnov = new Coach("Смирнов", "Н.А.", "");
        Coach volkova = new Coach("Волкова", "Г.Ю.", "");

        Group g1 = new Group("группа 1", Age.CHILD, 60);
        Group g2 = new Group("группа 2", Age.CHILD, 60);
        Group g3 = new Group("группа 3", Age.CHILD, 60);
        Group g4 = new Group("группа 4", Age.CHILD, 60);
        Group g8 = new Group("группа 8", Age.CHILD, 60);
        Group g11 = new Group("группа 11", Age.CHILD, 60);
        Group g13 = new Group("группа 13", Age.CHILD, 60);
        Group g15 = new Group("группа 15", Age.CHILD, 60);
        Group g18 = new Group("группа 18", Age.CHILD, 60);
        Group g88 = new Group("группа 88", Age.CHILD, 60);

        t.addNewTrainingSession(new TrainingSession(g1, shmotkov, DayOfWeek.MONDAY, new TimeOfDay(10,0)));
        t.addNewTrainingSession(new TrainingSession(g2, shmotkov, DayOfWeek.MONDAY, new TimeOfDay(13,0)));
        t.addNewTrainingSession(new TrainingSession(g18, semenov, DayOfWeek.MONDAY, new TimeOfDay(14,0)));

        t.addNewTrainingSession(new TrainingSession(g3, semenov, DayOfWeek.TUESDAY, new TimeOfDay(12,0)));
        t.addNewTrainingSession(new TrainingSession(g2, shmotkov, DayOfWeek.TUESDAY, new TimeOfDay(15,0)));

        t.addNewTrainingSession(new TrainingSession(g1, tikhomirov, DayOfWeek.WEDNESDAY, new TimeOfDay(10,0)));
        t.addNewTrainingSession(new TrainingSession(g2, belyaev, DayOfWeek.WEDNESDAY, new TimeOfDay(12,0)));
        t.addNewTrainingSession(new TrainingSession(g4, morev, DayOfWeek.WEDNESDAY, new TimeOfDay(14,0)));

        t.addNewTrainingSession(new TrainingSession(g15, uksusov, DayOfWeek.THURSDAY, new TimeOfDay(13,0)));
        t.addNewTrainingSession(new TrainingSession(g15, smirnov, DayOfWeek.THURSDAY, new TimeOfDay(15,0)));

        t.addNewTrainingSession(new TrainingSession(g11, mironov, DayOfWeek.FRIDAY, new TimeOfDay(10,0)));
        t.addNewTrainingSession(new TrainingSession(g88, strashnaya, DayOfWeek.FRIDAY, new TimeOfDay(12,0)));
        t.addNewTrainingSession(new TrainingSession(g8, strashnaya, DayOfWeek.FRIDAY, new TimeOfDay(14,0)));

        t.addNewTrainingSession(new TrainingSession(g13, veselov, DayOfWeek.SATURDAY, new TimeOfDay(13,0)));
        t.addNewTrainingSession(new TrainingSession(g4, volkova, DayOfWeek.SATURDAY, new TimeOfDay(15,0)));
    }
}