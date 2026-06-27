package Fitness_Workout_Logger;

import java.util.Scanner;

public class DataEntry {
    User u1;
    public void selfData(){
        Scanner sc=new Scanner(System.in);
        System.out.println("\n----Welcome to Fitness Workout Logger----\n");
        System.out.println("Enter your name: ");
        String name=sc.nextLine();
        System.out.println("Enter your Age: ");
        int age=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter your Gender: ");
        String gender=sc.nextLine();
        System.out.println("Enter your Weight: ");
        double weight=sc.nextDouble();
        System.out.println("Enter your Height: ");
        double height=sc.nextDouble();
        u1=new User(name,age,gender,weight,height);
    }
    public void display(){
        System.out.println(u1.toString());
    }

}
