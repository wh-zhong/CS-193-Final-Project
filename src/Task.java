import java.time.LocalDate;

public class Task {
    private int durationMin;
    private LocalDate dueDate; 
    private String name;

    public Task(int durationMin, LocalDate dueDate, String name) {
        this.durationMin = durationMin;
        this.dueDate = dueDate;
        this.name = name;
    }

    public int getDurationMin() {
        return durationMin;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public String getName() {
        return name;
    }
}