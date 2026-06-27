package Recursion;

import java.util.Arrays;

public class RecurBubble {
    public static void bubble(int[] arr,int row,int col,boolean swapped){
        if(row<0){
            return;
        }
        if(col<row){
            if(arr[col]>arr[col+1]){
                int temp=arr[col];
                arr[col]=arr[col+1];
                arr[col+1]=temp;
                swapped=true;
            }
            bubble(arr,row,col+1,swapped);
        }
        else{
            if(!swapped){
                return;
            }
            bubble(arr,row-1,0,false);
        }
    }

    public static void main(String[] args) {
        int[] arr={3,2,1,4,5,6,7};
        bubble(arr,arr.length-1,0,false);
        System.out.println(Arrays.toString(arr));
    }
}
