import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.DayOfWeek;

public class WorkoutTest {

    public static void main(String[] args) throws Exception {
        testWorkout();
        testInvalidWorkouts();
        testWeeklyStatistics();
        System.out.println("All tests passed.");
    }

    private static void testWorkout() {
        LocalDate date = LocalDate.now();
        Workout workout = new Workout("Bench Press", 3, 8, 135, date);

        check(workout.getExercise().equals("Bench Press"), "Exercise");
        check(workout.getSets() == 3, "Sets");
        check(workout.getReps() == 8, "Reps");
        check(workout.getWeight() == 135, "Weight");
        check(workout.getDate().equals(date), "Date");
    }

    private static void testInvalidWorkouts() {
        LocalDate date = LocalDate.now();

        // Check invalid values individually to verify constructor validation.
        checkInvalid("Bench Press", 0, 8, 135, date);
        checkInvalid("Bench Press", -3, 8, 135, date);
        checkInvalid("Bench Press", 3, 0, 135, date);
        checkInvalid("Bench Press", 3, -8, 135, date);
        checkInvalid("Bench Press", 3, 8, -135, date);
        checkInvalid("", 3, 8, 135, date);
        checkInvalid("Bench, Press", 3, 8, 135, date);
        checkInvalid("Bench Press", 3, 8, 135, null);
    }

    private static void testWeeklyStatistics() throws Exception {
        // Use a separate directory to avoid changing real workout records.
        Path tempDir = Files.createTempDirectory("workout-test-");

        try {
            LocalDate monday = LocalDate.now().with(DayOfWeek.MONDAY);
            LocalDate lastWeek = monday.minusDays(7);

            // Include an older workout to test the weekly date filter.
            String input = "1\nBench Press\n3\n8\n135\n" + monday + "\n"
                    + "1\nSquat\n3\n5\n185\n" + monday + "\n"
                    + "1\nDeadlift\n2\n5\n225\n" + lastWeek + "\n"
                    + "4\n";

            String firstRun = runProgram(tempDir, input);

            check(firstRun.contains("Workout logged successfully."),
                    "Workout logging");

            check(Files.exists(tempDir.resolve("workouts.csv")),
                    "CSV file created");

            // Restart the program to verify saved records are loaded.
            String output = runProgram(tempDir, "3\n4\n");

            check(output.contains("Exercises logged: 2"), "Weekly exercise count");
            check(output.contains("Total sets: 6"), "Weekly sets");
            check(output.contains("Total reps: 39"), "Weekly reps");
            check(output.contains("Total volume: 6015.0 lbs"), "Weekly volume");

            // History should still include workouts outside the current week.
            String history = runProgram(tempDir, "2\n4\n");

            check(history.contains("Bench Press"), "Saved bench press");
            check(history.contains("Squat"), "Saved squat");
            check(history.contains("Deadlift"), "Saved deadlift");

        } finally {
            // Remove test data even if one of the checks fails.
            Files.deleteIfExists(tempDir.resolve("workouts.csv"));
            Files.deleteIfExists(tempDir);
        }
    }

    private static String runProgram(Path directory, String input) throws Exception {

        String classPath = new File("out").getAbsolutePath();

        // Run Main separately to test actual menu input and output.
        ProcessBuilder builder = new ProcessBuilder("java", "-cp", classPath, "Main");

        builder.directory(directory.toFile());
        builder.redirectErrorStream(true);

        Process process = builder.start();

        // Send the menu choices and workout information to the program.
        try (var writer = process.outputWriter()) {
            writer.write(input);
        }

        String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);

        int exitCode = process.waitFor();

        // Show the program output if it crashes to make debugging easier.
        if (exitCode != 0) {
            throw new AssertionError("Program exited with code "
                    + exitCode + "\nProgram output:\n" + output);
        }

        return output;
    }

    private static void checkInvalid(String exercise, int sets, int reps, double weight, LocalDate date) {
        boolean rejected = false;

        try {
            new Workout(exercise, sets, reps, weight, date);
        } catch (IllegalArgumentException e) {
            rejected = true;
        }

        // Invalid inputs should always cause the constructor to reject them.
        check(rejected, "Invalid workout rejected");
    }

    private static void check(boolean condition, String name) {
        if (!condition) {
            throw new AssertionError("Test failed: " + name);
        }
    }
}
