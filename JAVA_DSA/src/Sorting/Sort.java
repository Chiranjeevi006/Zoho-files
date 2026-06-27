package Sorting;

import java.util.Arrays;

public class Sort {
    public static int[] bubbleSort(int[] arr){
        System.out.println("Welcome to Bubble Sort.......!");
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        return arr;
    }
    public static int[] bubbleSortOptimized(int[] arr){
        System.out.println("Welcome to Optimized Bubble Sort......!");
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            boolean swapped=false;
            for(int j=0;j<n-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    swapped=true;
                }
            }if(!swapped){
                break;
            }
        }
        return arr;
    }
    public static int[] insertionSort(int[] arr){
        System.out.println("Welcome to Insertion Sort......!");
        int len=arr.length;
        for(int i=0;i<len-1;i++){
            //int index=0;
            for(int j=i+1;j>0;j--){
                if(arr[j]<arr[j-1]){
                    int temp=arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;
                }
                else{
                    break;
                }
            }
        }return arr;
    }
    public static int[] selectionSort(int[] arr){
        //sort first small element
        System.out.println("Welcome to Selection Sort.........!");
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            int key=i;
            for(int j=i+1;j<n;j++){
                if(arr[key]>arr[j]){
                    key=j;
                }
            }
            int temp=arr[i];
            arr[i]=arr[key];
            arr[key]=temp;
        }return arr;
    }
    public static void quickSort(int[] arr,int low,int high){
//        int n=arr.length;
        if(low<high){
            int partion=quickHelp(arr,low,high);
            quickSort(arr,low,partion-1);
            quickSort(arr,partion+1,high);
        }
        //return arr;
    }
    public static int quickHelp(int[] arr,int left,int right){
        int pivot=arr[right];
        int i=left-1;
        for(int j=left;j<right;j++){
            if(arr[j]<pivot){
                i++;
                int temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
            }
        }
        int temp=arr[i+1];
        arr[i+1]=pivot;
        arr[right]=temp;
        return i+1;
    }

    public static void mergeSort(int[] arr,int left,int right){
        if(left<right){
            int mid=left+(right-left)/2;
            mergeSort(arr,left,mid);
            mergeSort(arr,mid+1,right);
            merge(arr,left,right,mid);
        }
    }
    private static void merge(int[] arr,int left,int right,int mid){
        int i=left;
        int j=mid+1;
        int k=0;
        int[] temp=new int[right-left+1];
        while(i<=mid && j<=right){
            if(arr[i]<arr[j]){
                temp[k++]=arr[i++];
            }
            else{
                temp[k++]=arr[j++];
            }
        }
        while(i<=mid){
            temp[k++]=arr[i++];
        }
        while(j<=right){
            temp[k++]=arr[j++];
        }
        for(int a=0;a<temp.length;a++){
            arr[left+a]=temp[a];
        }
    }
}
