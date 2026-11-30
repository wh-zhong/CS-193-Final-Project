import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.time.temporal.TemporalAdjusters;

public class Main {
    public static void main(String[] args) {
        IO.println("Wecome to your Scheduling Assistant!");

        Schedule schedule = new Schedule(new ArrayList<Event>(), new ArrayList<Task>(), 15);

        boolean scheduleFound = false;
        try {
            schedule.loadSchedule();
            String newSchedule = IO.readln("A saved schedule was found. Would you like to load it? (Y/N): ");

            while (!newSchedule.equalsIgnoreCase("Y") && !newSchedule.equalsIgnoreCase("N")) {
                IO.println("Invalid input. Please enter 'Y' or 'N'.");
                newSchedule = IO.readln("A saved schedule was found. Would you like to load it? (Y/N): ");
            }

            if (newSchedule.equalsIgnoreCase("Y")) {
                scheduleFound = true;
            } else if (newSchedule.equalsIgnoreCase("N")) {
                schedule.clearSchedule();
            }
        } catch (IOException | ClassNotFoundException e) {
            scheduleFound = false;
        }

        if (!scheduleFound) {
            LocalTime startOfDay = getTime("Enter the start of your day (format: HH:mm) in military time: ");
            LocalTime endOfDay = getTime("Enter the end of your day (format: HH:mm) in military time: ");

            schedule.setStartOfDay(startOfDay);
            schedule.setEndOfDay(endOfDay);

            int minTimeBetweenTasks = getNonnegativeInt("Enter the minimum time between tasks in minutes: ");
            schedule.setMinTimeBetweenTasksMin(minTimeBetweenTasks);

            int numEvents = getNonnegativeInt("Please enter the number of events you would like to add: ");

            for (int i = 0; i < numEvents; i++) {
                String day = IO.readln("Enter an integer representing the day of the week for event " + (i + 1) + " (0 = Monday, 6 = Sunday): ");

                int dayOfWeek = -1;
                while (dayOfWeek == -1) {
                    try {
                        dayOfWeek = Integer.parseInt(day);

                        if (dayOfWeek < 0 || dayOfWeek > 6) {
                            dayOfWeek = -1;
                            IO.println("Invalid input. Please enter an integer between 0 and 6.");
                            day = IO.readln("Enter an integer representing the day of the week for event " + (i + 1) + " (0 = Monday, 6 = Sunday): ");
                        }
                    } catch (NumberFormatException e) {
                        IO.println("Invalid input. Please enter a valid integer.");
                        day = IO.readln("Enter an integer representing the day of the week for event " + (i + 1) + " (0 = Monday, 6 = Sunday): ");
                    }
                }

                LocalTime startTime = getTime("Enter the start time for event " + (i + 1) + " (format: HH:mm) in military time: ");
                LocalTime endTime = getTime("Enter the end time for event " + (i + 1) + " (format: HH:mm) in military time: ");

                if (startTime.isAfter(endTime) || startTime.equals(endTime)) {
                    IO.println("Invalid input. Start time must be before end time.");
                    startTime = getTime("Enter the start time for event " + (i + 1) + " (format: HH:mm) in military time: ");
                    endTime = getTime("Enter the end time for event " + (i + 1) + " (format: HH:mm) in military time: ");
                } else if (startTime.isBefore(schedule.getStartOfDay()) || endTime.isAfter(schedule.getEndOfDay()) || startTime.isAfter(schedule.getEndOfDay()) || endTime.isBefore(schedule.getStartOfDay())) {
                    IO.println("Invalid input. Event times must be within the bounds of your day.");
                    startTime = getTime("Enter the start time for event " + (i + 1) + " (format: HH:mm) in military time: ");
                    endTime = getTime("Enter the end time for event " + (i + 1) + " (format: HH:mm) in military time: ");
                }

                DayOfWeek dayOfWeekEnum = DayOfWeek.of(dayOfWeek + 1);
                LocalDateTime start = startTime.atDate(LocalDate.now().with(TemporalAdjusters.nextOrSame(dayOfWeekEnum)));
                LocalDateTime end = endTime.atDate(LocalDate.now().with(TemporalAdjusters.nextOrSame(dayOfWeekEnum)));

                schedule.addEvent(new Event(start, end));
            }

            String saveSchedule = IO.readln("Would you like to save this schedule for future use? (Y/N): ");
            while (!saveSchedule.equalsIgnoreCase("Y") && !saveSchedule.equalsIgnoreCase("N")) {
                IO.println("Invalid input. Please enter 'Y' or 'N'.");
                saveSchedule = IO.readln("Would you like to save this schedule for future use? (Y/N): ");
            }

            if (saveSchedule.equalsIgnoreCase("Y")) {
                schedule.saveSchedule();
            }

            // This method is important because it ensures that events are sorted by their start time, which is crucial for the scheduling algorithm to work correctly.
            schedule.sortEvents();
        }
        
        int numTasks = getNonnegativeInt("Please enter the number of tasks you would like to add: ");

        for (int i = 0; i < numTasks; i++) {
            int duration = getNonnegativeInt("Enter the duration in minutes for task " + (i + 1) + ": ");


            int dayOfWeek = -1;
            String day = IO.readln("Enter an integer representing the day of the week when task " + (i + 1) + " is due (0 = Monday, 6 = Sunday): ");
            while (dayOfWeek == -1) {
                try {
                    dayOfWeek = Integer.parseInt(day);

                    if (dayOfWeek < 0 || dayOfWeek > 6) {
                        dayOfWeek = -1;
                        IO.println("Invalid input. Please enter an integer between 0 and 6.");
                        day = IO.readln("Enter an integer representing the day of the week when task " + (i + 1) + " is due (0 = Monday, 6 = Sunday): ");
                    }
                } catch (NumberFormatException e) {
                    IO.println("Invalid input. Please enter a valid integer.");
                    day = IO.readln("Enter an integer representing the day of the week when task " + (i + 1) + " is due (0 = Monday, 6 = Sunday): ");
                }
            }

            DayOfWeek dayOfWeekEnum = DayOfWeek.of(dayOfWeek + 1);
            LocalDate dueDate = LocalDate.now().with(TemporalAdjusters.nextOrSame(dayOfWeekEnum));

            String name = IO.readln("Enter the name for task " + (i + 1) + " (Leave this blank for no description): ");
            if (name.trim().isEmpty()) {
                name = Integer.toString(i + 1);
            }

            schedule.addTask(new Task(duration, dueDate, name.trim()));
        }

        schedule.calculateSchedule();
    }

    private static int getNonnegativeInt(String message) {
        int value = -1;
        while (value == -1) {
            try {
                value = Integer.parseInt(IO.readln(message));
                if (value < 0) {
                    value = -1;
                    IO.println("Invalid input. Please enter a non-negative integer.");
                }
            } catch (NumberFormatException e) {
                IO.println("Invalid input. Please enter a valid integer.");
            }
        }
        return value;
    }

    private static LocalTime getTime(String message) {
        String input = IO.readln(message);
        LocalTime time = null;
        while (time == null) {
            try {
                time = LocalTime.parse(input);
            } catch (Exception e) {
                IO.println("Invalid time format. Please use the format HH:mm.");
                input = IO.readln(message);
            }
        }
        return time;
    }
}