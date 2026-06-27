package Twelve;

public class Segment {
    public int countSegments(String s) {
        int n=s.length();
        if(n==0){
            return 0;
        }
        boolean gate=false;
        int count=0;
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            if(c!=' '){
                gate=true;
            }
            if(gate){
                if(c==' '){
                    count++;
                    gate=false;
                }
            }
        }
        return (s.charAt(n-1)!=' ')?count+1:count;
    }

    public static void main(String[] args) {
        String s="Hello, my name is John";
        Segment obj=new Segment();
        System.out.println(obj.countSegments(s));
    }
}
