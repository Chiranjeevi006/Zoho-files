package Recursion;

import java.util.ArrayList;

public class Dice {
    public static void diceCombination(String p,int num){

        if(num==0){
            System.out.println(p);
        }

        for(int i=1;i<=6 && i<=num;i++){
            diceCombination(p+" "+i,num-i);
        }
    }

    public static ArrayList<String> diceCombinationList(String p, int num){

        if(num==0){
            ArrayList<String> list=new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list=new ArrayList<>();
        for(int i=1;i<=6 && i<=num;i++){
            ArrayList<String> list1=diceCombinationList(p+" "+i,num-i);
            list.addAll(list1);
        }
        return list;
    }

    public static void main(String[] args) {
        diceCombination("",4);
        ArrayList<String> ans=diceCombinationList("",4);
        System.out.println(ans);
    }
}
