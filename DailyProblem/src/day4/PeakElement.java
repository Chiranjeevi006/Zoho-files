package day4;

public class PeakElement {
    public int findPeakElement(int[] nums) {
        // int n=nums.length;
        // int prev=nums[0];
        // if(n==1){
        //     return 0;
        // }
        // if(n==2){
        //     return (prev>nums[1])?0:1;
        // }
        // for(int i=0;i<n-1;i++){
        //     if(prev<=nums[i]&&nums[i]>nums[i+1]){
        //         return i;
        //     }
        //     else{
        //         prev=nums[i];
        //     }
        // }
        // return n-1;
        int left=0;
        int right=nums.length-1;
        while(left<right){
            int mid=left+(right-left)/2;
            if(nums[mid]>nums[mid+1]){
                right=mid;
            }
            else{
                left=mid+1;
            }
        }
        return left;
    }

    public static void main(String[] args) {
        int[] arr={12,34,1,3,4,6};
        PeakElement obj=new PeakElement();
        System.out.println(obj.findPeakElement(arr));
    }
}
