package day4;

import java.util.HashMap;

public class Majority {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int n=nums.length;
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
            if(map.get(i)>n/2){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr={1,2,1,2,1};
        Majority obj=new Majority();
        System.out.println(obj.majorityElement(arr));
    }
}
