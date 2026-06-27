package ten;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DailyProblem p=new DailyProblem();
        Scanner sc=new Scanner(System.in);
        int arr[]={ 3, 4, 0, -1, 2};
        int arr1[]={-1, 0, 3, 2};
        System.out.println(Arrays.toString(p.productOfArray(arr)));
        System.out.println(p.removeVowels("Compuuter"));
        System.out.println(p.numberExpand(12040));
        System.out.println(p.extraElement(arr,arr1));
    }
}
