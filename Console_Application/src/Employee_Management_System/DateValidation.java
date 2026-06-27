package Employee_Management_System;

import java.util.Scanner;

public class DateValidation {
        public String dateValidation(Scanner sc){
            String a=sc.nextLine();
            if(a.length()!=10){
                System.out.println("Entered Wrong Format: ");
                System.out.println("Enter Again: ");
                return dateValidation(sc);
            }
            for(int i=0;i<10;i++){
                if(i==2||i==5){
                    if(a.charAt(i)!='-'){
                        System.out.println("Entered Wrong Format: ");
                        System.out.println("Enter Again: ");
                        return dateValidation(sc);
                    }
                }
//            else if(i==3||i==4){
//                if(!(a.charAt(i)-48>=0&&a.charAt(i)-48<=9)){
//                    System.out.println("Entered Wrong Format: ");
//                    System.out.println("Enter Again: ");
//                    dateValidation(sc);
//                }
//            }
                else{
                    if(!(a.charAt(i)-48>=0&&a.charAt(i)-48<=9)){
                        System.out.println("Entered Wrong Format: ");
                        System.out.println("Enter Again: ");
                        return dateValidation(sc);
                    }
                }
            }return a;
        }
}
