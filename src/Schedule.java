import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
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

    private int minTimeBetweenTasksMin;

    public Schedule(ArrayList<Event> events, ArrayList<Task> tasks, int minTimeBetweenTasksMin) {
        this.events = events;
        this.tasks = tasks;
        this.minTimeBetweenTasksMin = minTimeBetweenTasksMin;
    }

    public int getMinTimeBetweenTasksMin() {
        return minTimeBetweenTasksMin;
    }

    public void setMinTimeBetweenTasksMin(int minTimeBetweenTasksMin) {
        this.minTimeBetweenTasksMin = minTimeBetweenTasksMin;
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

    public void sortEvents() {
        events.sort(Comparator.comparing(Event::getStart));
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

                    if (task.getDueDate().getDayOfWeek().getValue() > day.getValue() && task.getDurationMin() + minTimeBetweenTasksMin <= blockDuration.toMinutes()) {
                        // Schedule the task in this block
                        IO.println("Scheduling task '" + task.getName() + "' from " + start.plusMinutes(minTimeBetweenTasksMin) + " to " + start.plusMinutes(task.getDurationMin()) + " on " + LocalDate.now().with(TemporalAdjusters.nextOrSame(day)));
                        blocks[i][0] = start.plusMinutes(task.getDurationMin() + minTimeBetweenTasksMin); // Update the start time of the block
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

        for (int i = events.size() - 1; i >= 0; i--) {
            Event curr = events.get(i);

            if (day != curr.getStart().getDayOfWeek()) {
                continue;
            }

            LocalTime start = curr.getEnd().toLocalTime();

            timeBlocks.add(new LocalTime[]{start, endOfDay});
            break; // Only add the last block after the last event
        }

        return timeBlocks.toArray(new LocalTime[0][]);
    }

    public void saveSchedule() {
        try {ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("../bin/schedule.txt"));
            out.writeInt(minTimeBetweenTasksMin);
            out.writeObject(startOfDay);
            out.writeObject(endOfDay);

            for (int i = 0; i < events.size(); i++) {
                Event event = events.get(i);
                out.writeObject(event);
            }

            out.close();
            IO.println("Schedule saved successfully.");
        } catch (IOException e) {
            IO.println("Error saving schedule: " + e.getMessage());
        }
    }

    public void loadSchedule() throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("../bin/schedule.txt"))) {
            minTimeBetweenTasksMin = in.readInt();
            startOfDay = (LocalTime) in.readObject();
            endOfDay = (LocalTime) in.readObject();
            events.clear();
            while (true) {
                try {
                    Event event = (Event) in.readObject();
                    events.add(event);
                } catch (EOFException e) {
                    break; // End of file reached
                }
            }
            IO.println("Schedule loaded successfully.");
        } catch (IOException e) {
            throw new IOException("Error loading schedule: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            throw new ClassNotFoundException("Error loading schedule: " + e.getMessage());
        }
    }

    public void clearSchedule() {
        events.clear();
        tasks.clear();
    }
}