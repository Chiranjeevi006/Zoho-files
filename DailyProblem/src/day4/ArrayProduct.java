package day4;

import java.util.Arrays;

public class ArrayProduct {
    public int[] productOfArray(int[] arr){
        int n=arr.length;
        int[] arr1=new int[n];
        arr1[0]=1;
        for(int i=1;i<n;i++){
            arr1[i]=arr1[i-1]*arr[i-1];
        }
        int left=1;
        for(int i=n-1;i>=0;i--){
            arr1[i] *=left;
            left*=arr[i];
        }
        return arr1;
    }

    public static void main(String[] args) {
        int[] arr={1,2,4,6,7};
        ArrayProduct obj=new ArrayProduct();
        System.out.println(Arrays.toString(obj.productOfArray(arr)));
    }
}
