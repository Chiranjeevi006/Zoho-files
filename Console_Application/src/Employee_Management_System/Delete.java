package Employee_Management_System;

import java.util.Scanner;

public class Delete {
    Employee emp;
    public void toDeleteEmployee(DataBase obj){
        if(obj.data.isEmpty()){
            System.out.println("No Employee Detail is Present");
            return;
        }
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Employee ID to remove: ");
        int empID=sc.nextInt();
        if(!(obj.data.containsKey(empID))){
            System.out.println("Invalid Employee ID try Again with Correct Employee ID");
            toDeleteEmployee(obj);
            return;
        }
        emp=obj.data.remove(empID);
    }
}
