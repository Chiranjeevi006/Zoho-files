package Employee_Management_System;

import java.util.Scanner;

public class NumberValidation {
    Scanner sc=new Scanner(System.in);
    public int number(){
        int a;
        try{
            a=sc.nextInt();
        }
        catch (Exception e){
            System.out.println("Entered Wrong Input----");
            System.out.println("Please Enter correct Number: ");
            sc.nextLine();
            return number();
        }
        return a;
    }
}
