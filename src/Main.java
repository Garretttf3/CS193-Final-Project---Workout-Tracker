
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static final String FILE_NAME = "workouts.csv";
    private static ArrayList<Workout> workouts = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Load existing records before the user starts logging new workouts.
        loadWorkouts();

        boolean running = true;

        while (running) {
            System.out.println("\nWorkout Tracker");
            System.out.println("1. Log Workout");
            System.out.println("2. View Workout History");
            System.out.println("3. Weekly Statistics");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    logWorkout(scanner);
                    break;
                case "2":
                    viewWorkouts();
                    break;
                case "3":
                    showWeeklyStatistics();
                    break;
                case "4":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }

        scanner.close();
        System.out.println("Goodbye!");
    }

    private static void logWorkout(Scanner scanner) {
        try {
            System.out.print("Exercise name: ");
            String exercise = scanner.nextLine();

            System.out.print("Sets: ");
            int sets = Integer.parseInt(scanner.nextLine());

            System.out.print("Reps: ");
            int reps = Integer.parseInt(scanner.nextLine());

            System.out.print("Weight (lbs): ");
            double weight = Double.parseDouble(scanner.nextLine());

            System.out.print("Date (YYYY-MM-DD): ");
            LocalDate date = LocalDate.parse(scanner.nextLine());
            // The constructor checks the values before the workout is saved.
            Workout workout = new Workout(exercise, sets, reps, weight, date);

            workouts.add(workout);
            // Save after each entry so workouts are not lost when exiting.
            saveWorkouts();

            System.out.println("Workout logged successfully.");

        } catch (NumberFormatException | DateTimeParseException e) {
            // Invalid numbers and dates should not close the program.
            System.out.println("Invalid number or date.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void viewWorkouts() {
        if (workouts.isEmpty()) {
            System.out.println("No workouts recorded.");
            return;
        }

        System.out.println("\nWorkout History:");

        for (Workout workout : workouts) {
            System.out.println(workout);
        }
    }

    private static void saveWorkouts() {
        // Rewrite the CSV with the current list to keep the file updated.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Workout workout : workouts) {
                writer.write(workout.getDate() + ","
                        + workout.getExercise() + ","
                        + workout.getSets() + ","
                        + workout.getReps() + ","
                        + workout.getWeight());

                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving workouts.");
        }
    }

    private static void loadWorkouts() {
        // Clear the list to avoid duplicates if this method runs again.
        workouts.clear();

        try (BufferedReader reader =
                new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {
                try {
                    // Keep empty fields so incomplete records can be detected.
                    String[] data = line.split(",", -1);

                    if (data.length != 5) {
                        continue;
                    }

                    // Use the constructor to validate saved records as well.
                    Workout workout = new Workout(
                            data[1],
                            Integer.parseInt(data[2]),
                            Integer.parseInt(data[3]),
                            Double.parseDouble(data[4]),
                            LocalDate.parse(data[0])
                    );

                    workouts.add(workout);

                } catch (IllegalArgumentException e) {
                    // Skip bad records without losing the rest of the file.
                    System.out.println("Skipping invalid record.");
                }
            }

        } catch (FileNotFoundException e) {
            // The file will not exist until the first workout is saved.

        } catch (IOException e) {
            System.out.println("Error loading workouts.");
        }
    }

    private static void showWeeklyStatistics() {
        if (workouts.isEmpty()) {
            System.out.println("No workouts recorded.");
            return;
        }

        LocalDate today = LocalDate.now();
        // Use Monday through Sunday as the current workout week.
        LocalDate startOfWeek = today.with(WeekFields.ISO.dayOfWeek(), 1);
        LocalDate endOfWeek = startOfWeek.plusDays(6);

        int exerciseCount = 0;
        int totalSets = 0;
        int totalReps = 0;
        double totalVolume = 0;

        for (Workout workout : workouts) {
            LocalDate date = workout.getDate();
            // Older workouts stay in history but do not affect this week's totals.
            if (!date.isBefore(startOfWeek) && !date.isAfter(endOfWeek)) {
                exerciseCount++;
                totalSets += workout.getSets();
                totalReps += workout.getSets() * workout.getReps();
                // Volume represents the total weight lifted across all repetitions.
                totalVolume += workout.getSets() * workout.getReps() * workout.getWeight();
            }
        }

        System.out.println("\nWeekly Workout Statistics");
        System.out.println("Week: " + startOfWeek + " to " + endOfWeek);
        System.out.println("Exercises logged: " + exerciseCount);
        System.out.println("Total sets: " + totalSets);
        System.out.println("Total reps: " + totalReps);
        System.out.printf("Total volume: %.1f lbs%n", totalVolume);
    }
}
