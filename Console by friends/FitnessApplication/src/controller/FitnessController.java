package controller;
import view.FitnessView;
import model.Exercise;
public class FitnessController {
    private FitnessView view;
    private Exercise[] routine;
    private String userName;
    private double userWeight;

    // Constructor connects the Controller to the View
    public FitnessController(FitnessView view) {
        this.view = view;
    }

    public void startApp() {
        view.displayHeader();

        // 1. Collect and Validate User Data via View
        this.userName = view.inputName();
        int age = view.inputAge("Age", 5);
        double height = view.inputHeight("Height (cm)");
        this.userWeight = view.inputWeight("Weight (kg)");

        // 2. Goal Selection using Switch Logic
        int goalChoice = view.inputGoalChoice();
        
        switch (goalChoice) {
            case 1:
                setWeightGainRoutine();
                break;
            case 2:
                setWeightLossRoutine();
                break;
            default:
                System.out.println("(!) Invalid choice. Loading default Weight Loss plan.");
                setWeightLossRoutine();
                break;
        }

        // 3. Execute the interactive workout loop
        runWorkoutSession();
    }

    // Module: Load Weight Gain Exercises
    private void setWeightGainRoutine() {
        routine = new Exercise[]{
            new Exercise("Barbell Squats", 4, 8, 5.0),
            new Exercise("Bench Press", 3, 10, 4.0),
            new Exercise("Deadlifts", 3, 5, 6.0),
            new Exercise("Pull-Ups", 3, 12, 3.5)
        };
        System.out.println("\n--- Weight Gain Plan Loaded ---");
    }

    // Module: Load Weight Loss Exercises
    private void setWeightLossRoutine() {
        routine = new Exercise[]{
            new Exercise("Burpees", 4, 15, 8.0),
            new Exercise("Jumping Jacks", 3, 30, 6.0),
            new Exercise("Mountain Climbers", 3, 20, 7.0),
            new Exercise("Treadmill Sprint", 5, 1, 10.0)
        };
        System.out.println("\n--- Weight Loss Plan Loaded ---");
    }

    // Module: Interactive Tracking Loop
    private void runWorkoutSession() {
        int completedCount = 0;
        double totalCalories = 0;

        System.out.println("\nStarting Workout for " + userName + "...");
        
        for (Exercise ex : routine) {
            // View asks the user if the specific exercise (with sets/reps) is done
            boolean isDone = view.askCompletion(ex.getDetails());
            
            if (isDone) {
                completedCount++;
                // Calorie calculation logic: (MET * weight * time_factor)
                // Assuming ~8 minutes per exercise (0.13 hours)
                totalCalories += (ex.getMetValue() * userWeight * 0.13);
                System.out.println("[Checked]");
            } else {
                System.out.println("[Skipped]");
            }
        }

        // 4. Final step: Show Summary via View
        view.displaySummary(userName, completedCount, routine.length, totalCalories);
    }
}