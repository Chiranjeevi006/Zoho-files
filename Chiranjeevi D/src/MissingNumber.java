import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
public class MissingNumber {
    public static ArrayList miss(int[] arr){
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        ArrayList<Integer> list=new ArrayList<>();
        HashSet<Integer> set=new HashSet<>();
        for(int i:arr){
            max=(max>i)?max:i;
            min=(min<i)?min:i;
            set.add(i);
        }
        for(int i=min;i<max;i++){
            if(!set.contains(i)){
                list.add(i);
            }
        }
        return list;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n =getNumber();
        int[] arr;
        if(n==0){
            System.out.println("Array is Empty");
            return;
        }
        arr=new int[n];
        //try{
            System.out.println("Enter values in array: ");
            for(int i=0;i<n;i++){
                arr[i]=getNumber();
            }
//        } catch (Exception e) {
//            System.out.println("You enterd Invalid one! Please enter Number");
//            e.printStackTrace();
//            return;
//        }
        System.out.println(miss(arr));
    }
    public static int getNumber(){
        Scanner sc=new Scanner(System.in);
        int n=0;
        try{
            n=sc.nextInt();
        }
        catch (Exception a){
            System.out.println("You enterd Invalid one! Please enter Number");
            return getNumber();
        }
        return n;
    }
}
