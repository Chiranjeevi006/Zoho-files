package models;

import java.time.LocalDate;
public class WorkoutEntry {
    private LocalDate date;
    private String exerciseName;
    private int sets;
    private int reps;
    private int weight;
    private String notes;

    public WorkoutEntry(LocalDate date, String exerciseName, int sets, int reps, int weight, String notes){
        this.date = date;
        this.exerciseName = exerciseName;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
        this.notes = notes;
    }

    public LocalDate getDate(){
        return date;
    }
    public void setDate(LocalDate date){
        this.date = date;
    }
    public String getExerciseName(){
        return exerciseName;
    }
    public void setExerciseName(String exerciseName){
        this.exerciseName = exerciseName;
    }
    public int getSets(){
        return sets;
    }
    public void setSets(int sets){
        this.sets = sets;
    }
    public int getReps(){
        return reps;
    }
    public void setReps(int reps){
        this.reps = reps;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String toCSV() {
        return date + "," + exerciseName + "," + sets + "," + reps + "," + weight + "," + notes;
    }
}
