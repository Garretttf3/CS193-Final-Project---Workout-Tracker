import java.time.LocalDate;

public class Workout {
    private String exercise;
    private int sets;
    private int reps;
    private double weight;
    private LocalDate date;

    public Workout(String exercise, int sets, int reps,
                   double weight, LocalDate date) {
        // Validate the workout here so invalid records cannot be stored.
        if (exercise == null || exercise.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid exercise name.");
        }

        if (sets <= 0 || reps <= 0 || weight < 0 || date == null) {
            throw new IllegalArgumentException("Invalid workout data.");
        }

        // Commas are not allowed because the CSV file uses them to separate values.
        if (exercise.contains(",")) {
            throw new IllegalArgumentException("Exercise names cannot contain commas.");
        }

        this.exercise = exercise.trim();
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
        this.date = date;
    }

    public String getExercise() {
        return exercise;
    }

    public int getSets() {
        return sets;
    }

    public int getReps() {
        return reps;
    }

    public double getWeight() {
        return weight;
    }

    public LocalDate getDate() {
        return date;
    }

    // Format workouts so they are easier to read in the history menu.
    public String toString() {
        return date + " | " + exercise + " | " + sets + " sets x " + reps + " reps | " + weight + " lbs";
    }
}
