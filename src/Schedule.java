import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalTime;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;

public class Schedule {
    private LocalTime startOfDay;
    private LocalTime endOfDay;

    private ArrayList<Event> events;
    private ArrayList<Task> tasks;

    public Schedule(ArrayList<Event> events, ArrayList<Task> tasks) {
        this.events = events;
        this.tasks = tasks;
    }

    public Event[] getEvents() {
        return events.toArray(new Event[0]);
    }

    public Task[] getTasks() {
        return tasks.toArray(new Task[0]);
    }

    public void addEvent(Event event) {
        events.add(event);
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public void setStartOfDay(LocalTime startOfDay) {
        this.startOfDay = startOfDay;
    }

    public void setEndOfDay(LocalTime endOfDay) {
        this.endOfDay = endOfDay;
    }

    public void calculateSchedule() {
        // Sort by due date
        // Done so that tasks with earlier due dates are scheduled first
        tasks.sort(Comparator.comparing(Task::getDueDate));

        // Implement scheduling logic here
        for (DayOfWeek day : DayOfWeek.values()) {
            int[] blocks = getBlocksByDay(day);

            for (int i = 0; i < blocks.length; i++) {
                int blockDuration = blocks[i];
                for (int j = 0; j < tasks.size(); j++) {
                    Task task = tasks.get(j);
                    if (task.getDueDate().getDayOfWeek().getValue() > day.getValue() && task.getDurationMin() <= blockDuration) {
                        // Schedule the task in this block
                        IO.println("Scheduling task '" + task.getName() + "' with duration " + task.getDurationMin() + " minutes on " + day);
                        blocks[i] -= task.getDurationMin();
                        // Remove the task from the list after scheduling
                        tasks.remove(j);
                        j--; // Lower the counter because we removed a task from the list
                    } else if (task.getDueDate().getDayOfWeek().getValue() <= day.getValue()) {
                        IO.println("Task '" + task.getName() + "' with duration " + task.getDurationMin() + " minutes cannot be scheduled on " + day + " as its due date is before.");
                        tasks.remove(j);
                        continue;
                    }
                }
            }
        }

    }

    private int[] getBlocksByDay(DayOfWeek day) {
        ArrayList<Integer> timeBlocks = new ArrayList<Integer>();
        for (int i = 0; i < events.size(); i++) {
            Event curr = events.get(i);

            if (day != curr.getStart().getDayOfWeek()) {
                continue;
            }

            LocalTime start;
            if (i == 0) {
                start = startOfDay;
            } else {
                start = events.get(i - 1).getEnd().toLocalTime();
            }

            LocalTime end = curr.getStart().toLocalTime();

            Duration duration = Duration.between(start, end);
            timeBlocks.add((int) duration.toMinutes());
        }

        timeBlocks.add((int) Duration.between(events.get(events.size() - 1).getEnd().toLocalTime(), endOfDay).toMinutes());

        return timeBlocks.stream().mapToInt(i -> i).toArray();
    }
}