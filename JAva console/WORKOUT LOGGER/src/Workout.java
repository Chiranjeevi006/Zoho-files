import java.time.LocalDate;
public class Workout {
    LocalDate date;
    String exercise;
    int sets;
    int reps;
    double weight;

    public Workout(LocalDate date, String exercise, int sets, int reps, double weight) {
        this.date = date;
        this.exercise = exercise;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
    }

    public String toCSV() {
        return date + "," + exercise + "," + sets + "," + reps + "," + weight;
    }

    @Override
    public String toString() {
        return date + " | " + exercise + " | Sets: " + sets + " | Reps: " + reps + " | Weight: " + weight + " kg";
    }
}