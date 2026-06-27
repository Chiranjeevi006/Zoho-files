package Recursion;

import java.util.Arrays;

public class Selection {
    public static void selection(int[] arr,int row,int col,int index){
        if(row<0){
            return;
        }
        if(col<=row){
            if(arr[col]>arr[index]){
                index=col;
            }
            selection(arr,row,col+1,index);
        }
        else{
            int temp=arr[row];
            arr[row]=arr[index];
            arr[index]=temp;
            selection(arr,row-1,0,0);
        }
    }
    public static void main(String[] args) {
        int[] arr={3,2,1,3,1,3,5,4,3,2,4,6,3,2,0};
        selection(arr,arr.length-1,0,0);
        System.out.println(Arrays.toString(arr));
    }
}
