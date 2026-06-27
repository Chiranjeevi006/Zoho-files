package Task_Management_System;

import java.util.ArrayList;
import java.util.HashMap;

public class DataBase {
    private HashMap<String,ArrayList<Task>> taskDb=new HashMap<>();
    private ArrayList<ArrayList<String>> users=new ArrayList<>();
    private DataBase(){

    }
    private static DataBase db;
    public static DataBase getInstance(){
        if(db==null){
            db=new DataBase();
        }
        return db;
    }
    public void toAddUsers(String name,String password){
        ArrayList<String> u=new ArrayList<>();
        u.add(name);
        u.add(password);
        users.add(u);
    }
    public void toAddTask(String date,Task task){
        taskDb.computeIfAbsent(date,a -> new ArrayList<>()).add(task);
    }
    public void taskDetails(){
        for(String date:taskDb.keySet()){
            System.out.println(taskDb.get(date));
        }
    }
}
