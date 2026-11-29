import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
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
            LocalTime[][] blocks = getBlocksByDay(day);

            for (int i = 0; i < blocks.length; i++) {


                for (int j = 0; j < tasks.size(); j++) {
                    Task task = tasks.get(j);

                    LocalTime start = blocks[i][0];
                    LocalTime end = blocks[i][1];
                    Duration blockDuration = Duration.between(start, end);

                    if (blockDuration.isZero() || blockDuration.isNegative()) {
                        break; // Skip this block if it has no duration
                    }

                    if (task.getDueDate().getDayOfWeek().getValue() > day.getValue() && task.getDurationMin() <= blockDuration.toMinutes()) {
                        // Schedule the task in this block
                        IO.println("Scheduling task '" + task.getName() + "' from " + start + " to " + start.plusMinutes(task.getDurationMin()) + " on " + LocalDate.now().with(TemporalAdjusters.nextOrSame(day)));
                        blocks[i][0] = start.plusMinutes(task.getDurationMin()); // Update the start time of the block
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

    private LocalTime[][] getBlocksByDay(DayOfWeek day) {
        ArrayList<LocalTime[]> timeBlocks = new ArrayList<LocalTime[]>();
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

            timeBlocks.add(new LocalTime[]{start, end});
        }

        timeBlocks.add(new LocalTime[]{events.get(events.size() - 1).getEnd().toLocalTime(), endOfDay});

        return timeBlocks.toArray(new LocalTime[0][]);
    }
}