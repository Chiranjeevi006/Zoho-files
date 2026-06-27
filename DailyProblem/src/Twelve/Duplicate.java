package Twelve;

import java.util.Arrays;

public class Duplicate {
    public int removeDuplicate(int[] arr){
        int k=0;
        //int n=arr.length;
//        for(int i=0;i<n;i++){
//            if(i>0 && arr[i]==arr[i-1]){
//                continue;
//            }
//            else{
//                arr[k]=arr[i];
//                k++;
//            }
//        }
        for(int num:arr){
            if(k==0||arr[k-1]!=num){
                arr[k++]=num;
            }
        }
        return k;
    }

    public static void main(String[] args) {
        int[] arr={0,0,1,1,1,2,2,3,3,4};
        Duplicate obj=new Duplicate();
        System.out.println(obj.removeDuplicate(arr));
        System.out.println(Arrays.toString(arr));
    }
}
