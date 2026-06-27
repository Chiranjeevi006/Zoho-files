package Recursion;

import java.util.ArrayList;

public class LinearSearch {
    static ArrayList<Integer> list=new ArrayList<>();
    public static void noOfIndexes(int[] arr,int index,int target){
        if(index==arr.length){
            return;
        }
        if(arr[index]==target){
            list.add(index);
        }
        noOfIndexes(arr,index+1,target);
    }
    public static int linearSearch(int[] arr,int index,int target){
        if(index==arr.length){
            return -1;
        }
        if(arr[index]==target){
            return index;
        }
        return linearSearch(arr,index+1,target);
    }
    public static void main(String[] args) {
        int[] arr={4,2,1,4,3,21,5,6,4};
        noOfIndexes(arr,0,4);
        System.out.println(list);
        System.out.println(linearSearch(arr,0,3));
    }
}
