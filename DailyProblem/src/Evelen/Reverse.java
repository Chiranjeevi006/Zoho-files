package Evelen;

public class Reverse {
    public int reverse(int num){
        int max=Integer.MAX_VALUE;
        int min=Integer.MIN_VALUE;
        int rev=0;
        while(num!=0){
            int digit=num%10;
            num/=10;
            if(rev>max/10||((rev==max/10)&&digit>7)){
                return 0;
            }
            if(rev<min/10||((rev==min/10)&&digit<-8)){
                return 0;
            }
            rev=(rev*10)+digit;
        }
        return rev;
    }

    public static void main(String[] args) {
        Reverse p=new Reverse();
        System.out.println(p.reverse(1534236469));
    }
}
