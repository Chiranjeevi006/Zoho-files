package Sorting;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
//        int[] arr={2,1,5,4,3};
//        Sort.bubbleSort(arr);
//        System.out.println("Bubble Sort:" +Arrays.toString(arr));
//        int[] arr1={2,1,6,4,3};
//        Sort.bubbleSortOptimized(arr1);
//        System.out.println("Optimized Bubble Sort:" +Arrays.toString(arr1));
//        int[] arr2={2,1,6,4,3};
//        Sort.insertionSort(arr2);
//        System.out.println("Insertion Sort:" +Arrays.toString(arr2));
//        int[] arr3={2,1,5,4,3};
//        Sort.selectionSort(arr3);
//        System.out.println("Selection Sort:" +Arrays.toString(arr3));
//        int[] arr4={2,1,5,4,3};
//        Sort.quickSort(arr4,0,arr4.length-1);
//        System.out.println("Quick Sort:" +Arrays.toString(arr4));
        int[] arr5={2,1,5,4,3};
        Sort.mergeSort(arr5,0,arr5.length-1);
        System.out.println(Arrays.toString(arr5));
    }
}
