package day4;
public class Addition1 {
    public String addStrings(String num1, String num2) {
        int n1=num1.length()-1;
        int n2=num2.length()-1;
        StringBuilder sum=new StringBuilder();
        int carry=0;
        int s1=0;
        int s2=0;
        while(n1>=0 || n2>=0 || carry!=0){
            s1=0;
            s2=0;
            if(n1>=0){
                s1=num1.charAt(n1)-48;
                n1--;
            }
            if(n2>=0){
                s2=num2.charAt(n2)-48;
                n2--;
            }
            int add=s1+s2+carry;
            carry=add/10;
            sum.append(add%10);
        }
        //sum.reverse();
        return sum.reverse().toString();
    }

    public static void main(String[] args) {
        Addition1 obj=new Addition1();
        String num1="123";
        String num2="121";
        System.out.println(obj.addStrings(num1,num2));
    }
}

