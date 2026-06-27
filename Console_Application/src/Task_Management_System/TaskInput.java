package Task_Management_System;

import java.util.Date;
import java.util.Scanner;

public class TaskInput {
    DataBase db=DataBase.getInstance();
    Scanner sc=new Scanner(System.in);
    Validation valid=new Validation();
    public void setTask(){
        System.out.println("\nEnter your task details here");
        System.out.println("Enter your Task name: ");
        String taskName=sc.nextLine();
        System.out.println("Enter your Task description: ");
        String description=sc.nextLine();
        System.out.println("Enter your Task Due Date(DD-MM-YYYY): ");
        String dueDate= valid.dateValidation();
        System.out.println("Enter your Task prirority: ");
        String priority=sc.nextLine();
        Task t1=new Task(taskName,description,dueDate,priority);
        db.toAddTask(dueDate,t1);
    }
}
