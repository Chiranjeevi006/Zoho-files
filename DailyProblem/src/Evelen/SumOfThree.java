package Evelen;

import java.util.ArrayList;
import java.util.Arrays;

public class SumOfThree {
    public ArrayList allTriplets (int[] arr,int target){
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        Arrays.sort(arr);
        int n=arr.length;
        int i=0;
        while(i<n-2){
            if(i>0&&arr[i]==arr[i-1]){
                i++;
                continue;
            }
            int left=i+1;
            int right=n-1;
            while(left<right){
                int sum=arr[i]+arr[left]+arr[right];
                if(sum==target){
                    ans.add(new ArrayList<>(Arrays.asList(arr[i],arr[left],arr[right])));
                    while(left<right && arr[left]==arr[left+1]) left++;
                    while(left<right && arr[right]==arr[right-1]) right--;
                    left++;
                    right--;
                }
                else if(sum>target){
                    right--;
                }
                else if(sum<target){
                    left++;
                }
            }
            i++;
        }
        return ans;
    }

    public static void main(String[] args) {
        SumOfThree obj=new SumOfThree();
        System.out.println(obj.allTriplets(new int[]{-1,0,1,2,-1,-4},0));
    }
}
