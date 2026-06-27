package Recursion;

public class Product {
    public static int productOfDigit(int n){
        if(n<10){
            return n;
        }
        return (n%10)*productOfDigit(n/10);
    }

    public static void main(String[] args) {
        int product=productOfDigit(2374);
        System.out.println(product);
    }
}
