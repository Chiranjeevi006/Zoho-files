package Employee_Management_System;

import java.util.HashMap;

public class DataBase {

    HashMap<Integer,Employee> data=new HashMap<>();
    int id=1;
    public void list(){
        if(data.isEmpty()){
            System.out.println("No Employee Detail is Present");
            return;
        }
        System.out.println(data);
    }
}
