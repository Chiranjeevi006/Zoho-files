package view;
import java.util.Scanner;

public class FitnessView {
    private Scanner sc = new Scanner(System.in);

    public void displayHeader() {
        System.out.println("\n==========================================");
        System.out.println("      FITNESS TRACKER: SETS & REPS        ");
        System.out.println("==========================================");
    }

    public String inputName() {
        while (true) {
            System.out.print("Enter Name: ");
            String n = sc.nextLine().trim();
            if (!n.isEmpty()) return n;
            System.out.println(" Name cannot be empty.");
        }
    }

    public int inputAge(String label, int min) {
        while (true) {
            try {
                System.out.print("Enter " + label + ": ");
                int val = Integer.parseInt(sc.nextLine());
                if (val >= min) return val;
                System.out.println("Must be at least " + min);
            } catch (Exception e) {
                System.out.println("Invalid input. Enter a number.");
            }
        }
    }

    public double inputHeight(String label) {
        while (true) {
            try {
                System.out.print("Enter " + label + ": ");
                double h = Double.parseDouble(sc.nextLine());
                if (h < 110) {
                    System.out.println(" Height too low for this application (min 110cm)");
                } else if (h > 250) {
                    System.out.println("Please enter a realistic Height (Max 250cm).");
                } else {
                    return h; // Valid input
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Enter a decimal.");
            }
        }
    }
    public double inputWeight(String label) {
        while (true) {
            try {
                System.out.print("Enter " + label + ": ");
                double w = Double.parseDouble(sc.nextLine());
                if (w < 14) {
                    System.out.println(" Weight too low for this application (min 15kgs).");
                } else if (w > 350) {
                    System.out.println(" Please enter a realistic weight (Max 350kg).");
                } else {
                    return w; // Valid input
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Enter a decimal.");
            }
        }
    }
    public int inputGoalChoice() {
        while (true) {
            try {
                System.out.println("\nSelect Your Goal:");
                System.out.println("1. Weight Gain");
                System.out.println("2. Weight Loss");
                System.out.print("Enter Choice (1 or 2): ");
                
                int val = Integer.parseInt(sc.nextLine());
                
                if (val == 1 || val == 2) {
                    return val;
                } else {
                    System.out.println("(!) Please select either 1 or 2.");
                }
            } catch (Exception e) {
                System.out.println("(!) Invalid input. Please enter a number.");
            }
        }
    }

    public boolean askCompletion(String details) {
        System.out.println("\nCURRENT TASK: " + details);
        System.out.print("Did you finish all sets? (y/n): ");
        return sc.nextLine().equalsIgnoreCase("y");
    }

    public void displaySummary(String name, int done, int total, double calories) {
        System.out.println("\n===============================");
        System.out.println("       WORKOUT COMPLETE!       ");
        System.out.println("===============================");
        System.out.println("User: " + name);
        System.out.println("Progress: " + done + "/" + total + " exercises");
        System.out.println("Total Burned: " + Math.round(calories) + " kcal");
        System.out.println("===============================");
    }
}