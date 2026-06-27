package Task_Management_System;

import java.util.Scanner;

public class Login {
    Scanner sc=new Scanner(System.in);
    private String name;
    private String password;
    public void loginPage(){
        System.out.println("Enter your Name: ");
        this.name= sc.nextLine();
        System.out.println("Enter your Password: ");
        this.password= sc.nextLine();
    }
    public void register(){
        System.out.println("Enter your Name: ");
        this.name= sc.nextLine();
        System.out.println("Enter your Password: ");
        this.password= sc.nextLine();
    }
}
