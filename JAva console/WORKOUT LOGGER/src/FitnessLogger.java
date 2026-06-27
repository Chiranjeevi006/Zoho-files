import java.io.*;
import java.util.*;
import java.time.LocalDate;

public class FitnessLogger{
    static Scanner sc = new Scanner(System.in);
    static final String FILE_NAME = "workout.csv";
    static ArrayList<Workout> workouts = new ArrayList<>();

    public static void main(String[] args) {
        loadWorkouts();

        while (true) {
            showMenu();
            int choice = getInt("Enter choice: ");

            switch (choice) {
                case 1: addWorkout(); break;
                case 2: viewAllWorkouts(); break;
                case 3: viewByDate(); break;
                case 4: deleteWorkout(); break;
                case 5:
                    saveWorkout();
                    System.out.println("\nThank you! Keep training! ");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void showMenu(){
        System.out.println("\n ----- FITNESS LOGGER ------");
        System.out.println("1. Add Workout");
        System.out.println("2. View All Workouts");
        System.out.println("3. View Workouts by Date");
        System.out.println("4. Delete Workout");
        System.out.println("5. Exit");
        System.out.println("----------------------------");
    }

    static void addWorkout() {
        System.out.println("\n ----- ADD WORKOUT -----");

        LocalDate date;

        while (true) {
            try {
                System.out.print("Enter the Date YYYY-MM-DD (or) Press Enter to auto select today: ");
                String inp = sc.nextLine().trim();

                if (inp.isEmpty()) {
                    date = LocalDate.now();   // ✅ correct
                } else {
                    date = LocalDate.parse(inp);
                }
                break;
            } catch (Exception e) {
                System.out.println("Invalid date format! Please use YYYY-MM-DD");
            }
        }

        System.out.print("Exercise Name: ");
        String exerciseName = sc.nextLine();

        int sets = getInt("Enter No.of Sets : ");
        int reps = getInt("Enter No.of Reps : ");
        double weight = getDouble("Enter the Weight : ");

        Workout w = new Workout(date, exerciseName, sets, reps, weight);
        workouts.add(w);
        saveWorkout();

        System.out.println("--------------- Workout added! ---------------");
    }


    static void viewAllWorkouts() {
        System.out.println("\n--- All Workouts ---");
        if (workouts.isEmpty()) {
            System.out.println("No workouts found!");
            return;
        }

        for (int i = 0; i < workouts.size(); i++) {
            System.out.println((i + 1) + ". " + workouts.get(i));
        }
    }

    static void viewByDate(){
        System.out.print("\nEnter date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(sc.nextLine());

        System.out.println("\n--- Workouts on " + date + " ---");
        boolean found = false;

        for (Workout w : workouts) {
            if (w.date.equals(date)) {
                System.out.println(w);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No workouts found on this Date!");
        }
    }

    static void deleteWorkout() {
        viewAllWorkouts();
        if (workouts.isEmpty()) return;

        int num = getInt("\nEnter workout number to delete: ");

        if (num > 0 && num <= workouts.size()) {
            workouts.remove(num - 1);
            saveWorkout();
            System.out.println("✓ Workout deleted!");
        } else {
            System.out.println("Invalid number!");
        }
    }

    static void saveWorkout() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));
            for (Workout w : workouts) {
                writer.write(w.toCSV());
                writer.newLine();
            }
            writer.close();
        } catch (Exception e) {
            System.out.println("Error saving file !");
        }
    }


    static void loadWorkouts(){
        try{
            File file = new File(FILE_NAME);
            if(!file.exists()){
                file.createNewFile();
                return;
            }
            BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
            String line;
            while((line = reader.readLine()) != null){
                String[] list = line.split(",");
                if(list.length == 5){
                    Workout w = new Workout( LocalDate.parse(list[0]),
                         list[1], Integer.parseInt(list[2]), Integer.parseInt(list[3]), Double.parseDouble(list[4]));
                    workouts.add(w);
                }
            }
            reader.close();
            System.out.println("Loaded " + workouts.size() + " workouts.");
        } catch(Exception e){
            System.out.println("Error loading file: " + e.getMessage());
        }
    }
    static int getInt(String message){
        while(true){
            try{
                System.out.print("\n"+message);
                return Integer.parseInt(sc.nextLine());

            } catch(Exception e){
                System.out.println("Please enter a valid number!");
            }
        }
    }

    static double getDouble(String message) {
        while (true) {
            try {
                System.out.print("\n"+message);
                return Double.parseDouble(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }
}
