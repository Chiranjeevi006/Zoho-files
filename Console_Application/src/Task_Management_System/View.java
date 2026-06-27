package Task_Management_System;

import java.util.Scanner;

public class View {
    TaskServiceImp imp=new TaskServiceImp();
    public void ui(){
        Scanner sc=new Scanner(System.in);
        System.out.println("\n====Welcome to task management system====");
        int choice;
        do{
            System.out.println("\n1.To add task");
            System.out.println("2.To edit any task");
            System.out.println("3.To delete any task");
            System.out.println("4.To filter task by Priority");
            System.out.println("5.For Task Display");
            System.out.println("Press any other key to Exit");
            System.out.println("\nEnter your choice: ");
            choice=sc.nextInt();
            switch (choice){
                case 1:
                    imp.addTask();
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    imp.display();
                    break;
                default:
                    System.out.println("====Existing from the task====");
                    break;
            }
        }
        while(choice<7);
    }
}
