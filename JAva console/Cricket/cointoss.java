package Cricket;

import java.util.Random;
import java.util.Scanner;

public class cointoss {
    boolean youBat=false;
    boolean oppositeBat=false;
    String choice;
    Random get = new Random();
    Scanner sc = new Scanner(System.in);
    int count=0;
    cointoss() {
        message();
    }
    public void message(){
        System.out.println("\nToss time Choose \"Head\" or \"Tail\": ");
        choice = sc.nextLine();
        if(choice.equalsIgnoreCase("Head")||choice.equalsIgnoreCase("Tail")){
            performToss();
        }
        else{
            count++;
            tryAgain();
        }
    }
    public void tryAgain(){
        if(count<=3){
            System.out.println("You Entered Wrong Key");
            System.out.println("\nChoose the correct One");
            message();
        }
        else{
            System.out.println("Sorry you give wrong input many times!");
        }
        
    }
    public void performToss() {
        String a = toss();
        if (a.equals(choice)) {
            System.out.println("===Congratulations you won the toss.....!===");
            youWon();

        } else {
            System.out.println("Opposite team  won the toss");
            opponentWons();
        }
    }

    public String toss() {
        int tos = get.nextInt(2);
        if (tos == 0) {
            return "Head";
        } else {
            return "Tail";
        }
    }

    public void opponentWons() {
        int i = get.nextInt(2);
        switch (i) {
            case 0:
                System.out.println("Opponent Choose to Bat First");
                boolean oppositeBat=true;
                break;

            case 1:
                System.out.println("Opponent Choose to Bowl First");
                youBat=true;
                break;
        }
    }

    public void youWon() {
        System.out.println("Would You Choose to \"Bat\" or \"Bowl\" first: ");
        String urChoice = sc.nextLine();
        if (urChoice.equalsIgnoreCase("Bat")) {
            System.out.println("You choose to Bat First");
            boolean youWonToss=true;
        } else if (urChoice.equalsIgnoreCase("Bowl")) {
            System.out.println("You choose to Bowl First");
            oppositeBat=true;
        }
        else{
            System.out.println("You Entered Wrong Key");
            System.out.println("Choose Again\n");
            youWon();
        }
    }
}
