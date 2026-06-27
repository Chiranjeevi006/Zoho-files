package Recursion;

public class Linear {
    public static int linearSearch(int[] arr,int target,int index){
        int len=arr.length;
        if(index==len){
            return -1;
        }
        if(arr[index]==target){
            return index;
        }return linearSearch(arr,target,index+1);
    }

    public static void main(String[] args) {
        int[] arr={2,3,1,5,63,16,6};
        int target=-6;
        System.out.println(linearSearch(arr,target,0));
    }
}
