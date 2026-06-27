package Fitness_Workout_Logger;

import java.util.Scanner;

public class UI {
    public void start(){
        DataEntry person1=new DataEntry();
        person1.selfData();
        steps(person1);
    }
    public void steps(DataEntry person1){
        int n;
        Scanner sc=new Scanner(System.in);
        do{
            System.out.println("\n1.To add Exercise in a day");
            System.out.println("2.To Update a Day plan");
            System.out.println("3.To delete any Day's Plan");
            System.out.println("4.To view your complete workout plan");
            System.out.println("5.To view any Specific day's plan");
            System.out.println("6.To view your details");
            System.out.println("Press any other key to Logout");
            System.out.println("\nEnter your choice: ");
            n=sc.nextInt();
            switch(n){
                case 6:
                    person1.display();
                    break;
            }
        }while(n<7);
    }
}
