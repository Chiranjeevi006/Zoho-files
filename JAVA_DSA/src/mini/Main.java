package mini;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Random Quote API Viewer =====");
            System.out.println("1. Get Quote");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                RandomQuoteAPIViewer.getQuote();
            }
            else if (choice == 2) {
                System.out.println("Exiting program...");
                break;
            }
            else {
                System.out.println("Invalid choice! Try again.");
            }
        }

        sc.close();
    }
}
