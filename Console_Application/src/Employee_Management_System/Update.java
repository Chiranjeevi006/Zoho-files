package Employee_Management_System;

import java.util.Scanner;

public class Update {
    Employee emp;
    public void updateDetails(DataBase obj){
        if(obj.data.isEmpty()){
            System.out.println("No Employee Detail is Present");
            return;
        }
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Employee ID: ");
        int empID=sc.nextInt();
        if(!(obj.data.containsKey(empID))){
            System.out.println("Invalid Employee ID try Again with Correct Employee ID");
            updateDetails(obj);
            return;
        }
        emp=obj.data.get(empID);
        int a;
        do{
            System.out.println("1.To change Name");
            System.out.println("2.To change Department");
            System.out.println("3.To change Salary");
            System.out.println("4.To change Joining Date");
            System.out.println("5.To change Date of Birth");
            System.out.println("6.To change Designation");
            System.out.println("7.To change Gender");
            System.out.println("8.To Exist from update");
            System.out.println("Enter the number which filed your going to update: ");
            a=sc.nextInt();
            sc.nextLine();
            switch(a){
                case 1:
                    System.out.println("Enter the employee Name: ");
                    String name=sc.nextLine();
                    emp.setEmployeeName(name);
                    break;
                case 2:
                    System.out.println("Enter the employee Department: ");
                    String Department=sc.nextLine();
                    emp.setEmployeeDepartment(Department);
                    break;
                case 3:
                    System.out.println("Enter the employee Salary: ");
                    double salary=sc.nextDouble();
                    emp.setSalary(salary);
                    break;
                case 4:
                    System.out.println("Enter the employee Joining Date: ");
                    String date=new DateValidation().dateValidation(sc);
                    emp.setJoinDate(date);
                    break;
                case 5:
                    System.out.println("Enter the employee Date of Birth: ");
                    String DOB=new DateValidation().dateValidation(sc);
                    emp.setDOB(DOB);
                    break;
                case 6:
                    System.out.println("Enter Employee designation: ");
                    String designation=sc.nextLine();
                    emp.setDesignation(designation);
                case 7:
                    System.out.println("Enter the employee gender: ");
                    String gender=sc.nextLine();
                    emp.setGender(gender);
                    break;
                case 8:
                    System.out.println("Existing.......!");
                    break;
            }
        }while(a<8);
    }
}
