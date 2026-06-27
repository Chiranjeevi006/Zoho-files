package Recursion;

import java.util.ArrayList;

public class Permutations {
    public static void permutaion(String p, String s, ArrayList<String> list){
        if(s.isEmpty()){
            list.add(p);
            return;
        }
        int n=p.length()+1;
        char c=s.charAt(0);
        for(int i=0;i<n;i++){
            permutaion(p.substring(0,i)+c+p.substring(i),s.substring(1),list);

        }
    }

    public static ArrayList<String> permutaionNoRe(String p, String s){
        if(s.isEmpty()){
            ArrayList<String> list=new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> curr=new ArrayList<>();
        int n=p.length()+1;
        char c=s.charAt(0);
        for(int i=0;i<n;i++){
            ArrayList<String> before=permutaionNoRe(p.substring(0,i)+c+p.substring(i),s.substring(1));
            curr.addAll(before);
        }
        return curr;
    }

    public static void main(String[] args) {
        ArrayList<String> list=new ArrayList<>();
        ArrayList<String> ans=permutaionNoRe("","abc");
        System.out.println(ans);
    }
}
