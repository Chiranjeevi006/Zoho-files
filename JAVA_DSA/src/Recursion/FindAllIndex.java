package Recursion;

import java.util.ArrayList;

public class FindAllIndex {
   public static ArrayList findAllIndex1(int[] arr,int index,int target,ArrayList<Integer> list){
       if(index==arr.length){
           return list;
       }
       if(arr[index]==target){
           list.add(index);
       }
       return findAllIndex1(arr,index+1,target,list);
   }
    public static ArrayList findAllIndex2(int[] arr,int index,int target){
       ArrayList<Integer> list=new ArrayList<>();
        if(index==arr.length){
            return list;
        }
        if(arr[index]==target){
            list.add(index);
        }
        ArrayList<Integer> ansFromBeforeCalls=findAllIndex2(arr,index+1,target);
        list.addAll(ansFromBeforeCalls);
        return list;
    }
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,2,78,3,4,3,2,3};
        System.out.println(findAllIndex1(arr,0,3,new ArrayList<>()));
        System.out.println(findAllIndex2(arr,0,2));
    }
}
