package Employee_Management_System;

import java.util.Scanner;

public class SpecificSearch {
    Employee emp;
    public void specificSearch(DataBase obj){
        if(obj.data.isEmpty()){
            System.out.println("No Employee Detail is Present");
            return;
        }
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Employee ID: ");
        int empID=sc.nextInt();
        if(!(obj.data.containsKey(empID))){
            System.out.println("Invalid Employee ID try Again with Correct Employee ID");
            specificSearch(obj);
            return;
        }
        emp=obj.data.get(empID);
        System.out.println(emp);
    }
}
