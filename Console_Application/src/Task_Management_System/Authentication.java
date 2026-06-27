package Task_Management_System;

import java.util.Scanner;

public class Authentication {
    Login lg=new Login();
    Scanner sc=new Scanner(System.in);
    public void auth(){
        int a;
        System.out.println("1.For regestration");
        System.out.println("2.Login");
        System.out.println("Press any other key to Exit");
        System.out.println("Enter your choice: ");
        a=sc.nextInt();
        switch (a){
            case 1:
                lg.register();
                break;
            case 2:
                lg.loginPage();
                break;
            default:
                System.out.println("Invalid Option");
                auth();
        }
    }
}
