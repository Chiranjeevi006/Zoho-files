package Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubseqLoop {
    public static List<List<Integer>> subseq(int[] arr){
        List<List<Integer>> outer=new ArrayList<>();
        outer.add(new ArrayList<>());
        for(int num:arr){
            int n=outer.size();
            for(int i=0;i<n;i++){
                List<Integer> inner=new ArrayList<>(outer.get(i));  //We take outer and add every num form array
                inner.add(num);
                outer.add(inner);
            }
        }
        return outer;
    }

    public static List<List<Integer>> subseqDup(int[] arr){
        Arrays.sort(arr);
        List<List<Integer>> outer=new ArrayList<>();
        outer.add(new ArrayList<>());
        int before=arr[0]-1;//we keeping it for before number tracking
        for(int num:arr){
            int n=outer.size();
            int i=0;
            if(num==before){
                //if before num and current num are same means we should take i from n/2
                //This is because we have already added the current num to the inner list in the previous iteration and we should not add it again to the same inner list
                i=n/2;
            }
            for(;i<n;i++){
                List<Integer> inner=new ArrayList<>(outer.get(i));
                inner.add(num);
                outer.add(inner);
            }
            before=num;
        }
        return outer;
    }

    public static List<List<String>> subseq(String s){
        List<List<String>> outer=new ArrayList<>();
        outer.add(new ArrayList<>());
        for(char c:s.toCharArray()){
            int n=outer.size();
            for(int i=0;i<n;i++){
                List<String> inner=new ArrayList<>(outer.get(i));
                inner.add(c+"");
                outer.add(inner);
            }
        }
        return outer;
    }

    public static void main(String[] args) {
        List<List<Integer>> ans=subseq(new int[]{1,2,3});
        System.out.println(ans);

        List<List<String>> str=subseq("abc");
        System.out.println(str);

        List<List<Integer>> ans1=subseqDup(new int[]{1,2,2});
        System.out.println(ans1);

    }
}
