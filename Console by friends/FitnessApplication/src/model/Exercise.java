package model;

//Exercise.java
public class Exercise {
 private String name;
 private int sets;
 private int reps;
 private double metValue; // Metabolic Equivalent to calculate calories

 public Exercise(String name, int sets, int reps, double metValue) {
     this.name = name;
     this.sets = sets;
     this.reps = reps;
     this.metValue = metValue;
 }

 public String getDetails() {
     return name + " (" + sets + " sets x " + reps + " reps)";
 }

 public double getMetValue() { return metValue; }
}
