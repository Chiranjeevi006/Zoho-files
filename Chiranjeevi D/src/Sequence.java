import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
public class Sequence {
//    public static ArrayList longestConsecutive(int[] arr){
//        HashSet<Integer> set=new HashSet<>();
//        for(int i:arr){
//            set.add(i);
//        }
//        int longest=0;
//        ArrayList<Integer> ans=new ArrayList<>();
//        for(int i:arr){
//            ArrayList<Integer> dummy=new ArrayList<>();
//            dummy.add(i);
//            int temp=1;
//            int a=i;
//            while(set.contains(a+1)){
//                temp++;
//                a++;
//                dummy.add(a);
//            }
//            if(longest<temp){
//                longest=temp;
//                ans=dummy;
//            }
//        }return ans;
//    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = getNumber();
        if(n==0){
            System.out.println("Array is Empty");
            return;
        }
        int[] arr;
//        try{
//            System.out.println("Enter the size of the array: ");
//            n=sc.nextInt();
//            if(n==0){
//                System.out.println("Array is Empty");
//                return;
//            }
//        }
//        catch (Exception a){
//            System.out.println("You enterd Invalid one! Please enter Number");
//            return;
//        }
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
        //int[] arr={100,200,201,202,203,204,1,3,2};
        System.out.println("The Longest Consecutive sequence in an Array is: ");
        HashSet<Integer> set=new HashSet<>();
        for(int i:arr){
            set.add(i);
        }
        int longest=0;
        ArrayList<Integer> ans=new ArrayList<>();
        for(int i:arr){
            ArrayList<Integer> dummy=new ArrayList<>();
            dummy.add(i);
            int temp=1;
            int a=i;
            while(set.contains(a+1)){
                temp++;
                a++;
                dummy.add(a);
            }
            if(longest<temp){
                longest=temp;
                ans=dummy;
            }
        }
        System.out.println(longest);
        System.out.println(ans);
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
