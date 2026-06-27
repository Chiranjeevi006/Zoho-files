package Recursion;

public class Fact {
    public static int factorial(int n){
        if(n==1){
            return 1;
        }return n*factorial(n-1);
    }
    public int sumOfDigits(int n){
        if(n<10){
            return n;
        }
        return (n%10)+sumOfDigits(n/10);
    }

    public static void main(String[] args) {
        int n=5;
        int ans=factorial(5);
        System.out.println("Factorial of "+n+" is "+ans);
        int numSum=9112005;
        Fact mediator=new Fact();
        int sumOfDigits= mediator.sumOfDigits(numSum);
        System.out.println("The sum of digits of "+numSum+" is "+sumOfDigits);
    }
}
