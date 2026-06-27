package Recursion;

import java.util.ArrayList;

public class Subsequence {
    public static void subAssci(String p, String s,ArrayList<String> arr){
        if(s.isEmpty()){
            arr.add(p);
            return;
        }
        char c=s.charAt(0);
        subAssci(p+c,s.substring(1),arr);
        subAssci(p,s.substring(1),arr);
        subAssci(p+(c+0),s.substring(1),arr);
    }

    public static void main(String[] args) {
        ArrayList<String> arr=new ArrayList<>();
        subAssci("","abc",arr);
        System.out.println(arr);
    }
}
