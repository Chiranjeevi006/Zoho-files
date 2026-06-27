package Fitness_Workout_Logger;

import java.util.ArrayList;
import java.util.HashMap;

public class WorkLoadData {
    HashMap<String, ArrayList<ExcersiePlan>> dailyData=new HashMap<>();
    public void addExcersie(String day,ExcersiePlan excersie){
        dailyData.computeIfAbsent(day,a -> new ArrayList<>()).add(excersie);
    }
}
