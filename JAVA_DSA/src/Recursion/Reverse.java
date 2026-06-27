package Recursion;

public class Reverse {
    static int sum=0;
    public static int reverseANumber(int num){
        if(num<10){
            sum=sum*10+num;
        }
        else{
            sum=sum*10+(num%10);
            reverseANumber(num/10);
        }
        return sum;
    }
    public static int reverse1(int n){
        int digits=(int) Math.log10(n)+1;
        return helperReverse1(n,digits);
    }
    private static int helperReverse1(int num,int digits){
        if(num%10==num){
            return num;
        }
        int rem=num%10;
        return rem*(int)Math.pow(10,digits-1)+helperReverse1(num/10,digits-1);
    }
    public static int reverse2(int num,int sum){
        if(num==0){
            return sum;
        }
        int rem=num%10;
        sum=(sum*10+rem);
        return reverse2(num/10,sum);
    }
    public static void main(String[] args) {
        System.out.println("Reverse_Method1  "+reverseANumber(12245));
        System.out.println("Reverse_Method2  "+reverse1(93424));
        System.out.println("Reverse_Method3  "+reverse2(125203,0));
    }
}
