package Task_Management_System;

public class Task {
    private String taskTitle;
    private String description;
    private String dueDate;
    private String priority;
    private boolean isCompleted;

    Task(){

    }
    Task(String taskTitle,String description,String dueDate,String priority){
        this.taskTitle=taskTitle;
        this.description=description;
        this.dueDate=dueDate;
        this.priority=priority;
    }
    public void setTaskTitle(String taskTitle){
        this.taskTitle=taskTitle;
    }
    public void setDescription(String description){
        this.description=description;
    }
    public void setDueDate(String dueDate){
        this.dueDate=dueDate;
    }
    public void setPriority(String priority){
        this.priority=priority;
    }

    public String toString(){
        return "\nTask Title: "+taskTitle+"\nTask Description: "+description+"\nDue Date: "+dueDate+"\nPriority: "+priority;
    }
}
