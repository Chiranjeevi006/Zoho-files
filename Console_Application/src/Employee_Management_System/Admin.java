package Employee_Management_System;

import javax.xml.crypto.Data;
import java.util.HashMap;
import java.util.Scanner;

public class Admin {
    public void adminLoby(){
        DataBase obj=new DataBase();
        Update up=new Update();
        System.out.println("----Welcome Admin Board----");
        Scanner sc=new Scanner(System.in);
        int a;
        do {
            System.out.println("1.To add employee");
            System.out.println("2.To Update employee details");
            System.out.println("3.To See employee List");
            System.out.println("4.To Search for Specific employee");
            System.out.println("5.To delete an employee");
            System.out.println("6.Exist");
            System.out.println("Enter your Choice: ");
            a=sc.nextInt();
            switch (a){
                case 1:
                    obj.data.put(obj.id,new Employee(obj.id));
                    obj.id+=1;
                    break;
                case 2:
                    up.updateDetails(obj);
                    break;
                case 3:
                    obj.list();
                    break;
                case 4:
                    new SpecificSearch().specificSearch(obj);
                    break;
                case 5:
                    new Delete().toDeleteEmployee(obj);
                    break;
                case 6:
                    System.out.println("Existing.......!");
                    break;
            }
        }while(a<6);
    }
}
