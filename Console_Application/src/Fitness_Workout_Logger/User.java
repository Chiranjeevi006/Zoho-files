package Fitness_Workout_Logger;

import java.util.Scanner;

public class User {
    private String name;
    private int age;
    private String gender;
    private double weight;
    private double height;
    User(){

    }
    User(String name,int age,String gender,double weight,double height){
        this.name=name;
        this.age=age;
        this.gender=gender;
        this.weight=weight;
        this.height=height;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setAge(int age){
        this.age=age;
    }
    public void setGender(String gender){
        this.gender=gender;
    }
    public void setWeight(double weight){
        this.weight=weight;
    }
    public void setHeight(double height){
        this.height=height;
    }

    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public String getGender(){
        return gender;
    }
    public double getWeight(){
        return weight;
    }
    public double getHeight(){
        return height;
    }
    public String toString(){
        return "Name: "+name+"\nAge: "+age+"\nGender: "+gender+"\nWeight: "+weight+"\nHeight: "+height;
    }
}
