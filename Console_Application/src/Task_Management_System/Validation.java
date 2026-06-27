package Task_Management_System;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validation {
    Scanner sc=new Scanner(System.in);
    private String dueDate;
    private LocalDate date;

    public String dateValidation(){
        dueDate=sc.nextLine();
        String regex="^(0[1-9]|[12][0-9]|[3][0-1])-(0[1-9]|1[0-2])-\\d{4}$";
        Pattern pattern=Pattern.compile(regex);
        Matcher match= pattern.matcher(dueDate);
        if(match.matches()){
           try{
               DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd-MM-yyyy");
               date=LocalDate.parse(dueDate,formatter);
               if(date.getYear()<2000||date.getYear()>3000){
                   System.out.println("InvalidYear");
                   return dateValidation();
               }
               return date.toString();
           }
           catch(Exception e){
               System.out.println("Invalid Date\nEnter valid one: ");
               return dateValidation();
           }
        }
        else{
            System.out.println("Invalid Date\nEnter valid one: ");
            return dateValidation();
        }
    }
    public String validPrirority(){
        return "hii";
    }
}
