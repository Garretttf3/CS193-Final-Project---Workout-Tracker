import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static ArrayList<Workout> workouts = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\nWorkout Tracker");
            System.out.println("1. Log Workout");
            System.out.println("2. View Workout History");
            System.out.println("3. Exit");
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

            Workout workout = new Workout(
                    exercise, sets, reps, weight, date);

            workouts.add(workout);
            System.out.println("Workout logged successfully.");

        } catch (NumberFormatException | DateTimeParseException e) {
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
}
