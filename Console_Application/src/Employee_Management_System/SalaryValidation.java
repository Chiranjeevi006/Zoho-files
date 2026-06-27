package Employee_Management_System;

import java.util.Scanner;

public class SalaryValidation {
    public int salary(){
        int a=new NumberValidation().number();
        if(a<0){
            System.out.println("Salary Should be Greater than \"ZERO\"");
            System.out.println("Enter Valid One: ");
            return salary();
        }
        return a;
    }
}
