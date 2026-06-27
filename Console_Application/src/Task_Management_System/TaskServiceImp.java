package Task_Management_System;

public class TaskServiceImp implements TaskService{
    public void addTask(){
        TaskInput t1=new TaskInput();
        t1.setTask();
    }
    public void editTask(){

    }
    public void deleteTask(){

    }
    public void taskByPrirority(){

    }
    public void display(){
        DataBase db=DataBase.getInstance();
        db.taskDetails();
    }
}
