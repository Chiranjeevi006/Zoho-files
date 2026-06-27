package TicTacToe;

import java.util.Scanner;

public class Validation {
    public int rowCol(int n){
        int a;
        Scanner sc=new Scanner(System.in);
        try{
            a=sc.nextInt();
        }
        catch (Exception e){
            System.out.println("Entered invalid one.");
            System.out.println("Please Enter Number: ");
            sc.nextLine();
            return rowCol(n);
        }
        if(a>=n){
            System.out.println("Entered number is more than Game size");
            System.out.println("Enter number below "+n+" :");
            return rowCol(n);
        }
        return a;
    }
}
