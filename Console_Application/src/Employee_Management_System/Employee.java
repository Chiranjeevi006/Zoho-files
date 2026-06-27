package Employee_Management_System;
import java.util.Scanner;

public class Employee {
    private int employeeId=1;
    private String employeeName;
    private String employeeDepartment;
    private double salary;
    private String joinDate;
    private String DOB;
    private String gender;
    private String designation;

    Employee(int id){
        addEmployee(id);
    }

    Employee(int employeeId,String employeeName,String employeeDepartment,double salary,String joinDate,String DOB,String gender,String designation){
        this.employeeId=employeeId;
        this.employeeName=employeeName;
        this.employeeDepartment=employeeDepartment;
        this.salary=salary;
        this.joinDate=joinDate;
        this.DOB=DOB;
        this.gender=gender;
        this.designation=designation;
    }

    public void addEmployee(int employeeId){
        Scanner sc=new Scanner(System.in);
        this.employeeId=employeeId;
        System.out.println("Enter the Employee Details: ");
        System.out.println("Enter the Employee Name: ");
        this.employeeName=sc.nextLine();
        System.out.println("Enter Employee Department: ");
        this.employeeDepartment=sc.nextLine();
        System.out.println("Enter Employee Salary: ");
        this.salary=new SalaryValidation().salary();
        //sc.next();
        //sc.nextLine();
        System.out.println("Enter Joining Date(DD-MM-YYYY): ");
        this.joinDate= new DateValidation().dateValidation(sc);
        System.out.println("Enter DOB Date(DD-MM-YYYY): ");
        this.DOB= new DateValidation().dateValidation(sc);
        System.out.println("Enter Employee gender: ");
        this.gender=sc.nextLine();
        System.out.println("Enter Employee Designamtion: ");
        this.designation=sc.nextLine();
    }

    public void setEmployeeName(String name){
        this.employeeName=name;
    }

    public void setEmployeeDepartment(String employeeDepartment){
        this.employeeDepartment=employeeDepartment;
    }

    public void setSalary(double salary){
        this.salary=salary;
    }

    public void setJoinDate(String joinDate){
        this.joinDate=joinDate;
    }
    public void setDOB(String DOB){
        this.DOB=DOB;
    }

    public void setGender(String gender){
        this.gender=gender;
    }

    public void setDesignation(String designation){
        this.designation=designation;
    }
    public String toString(){
        return "Name: "+employeeName+", EmployeeId: "+employeeId+", Department: "+employeeDepartment+", Salary: "+salary+", Joining Date: "+joinDate+", DateOfBirth: "+DOB+", Gender: "+gender+", Designation: "+designation+"\n";
    }
}
