package Recursion;
import java.util.Scanner;
public class CountZero {
    public static int countZero(int num,int count){
        if(num%10==num){
            return count;
        }
        if(num%10==0){
            return countZero(num/10,count+1);
        }
        return countZero(num/10,count);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Number to Find the Zero's: ");
        int num=sc.nextInt();
        System.out.println("The number of Zero's in "+num+" is "+countZero(num,0));
    }
}
