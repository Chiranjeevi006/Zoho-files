package Twelve;

public class Target {
    public int findIndex(int[] arr,int target){
        int n=arr.length;
        int left=0;
        int right=n-1;
        int mid=0;
        while(left<=right){
            mid=left+(right-left)/2;
            if(arr[mid]==target){
                return mid;
            }
            else if(arr[mid]>target){
                right=mid-1;
            }
            else if(arr[mid]<target){
                left=mid+1;
            }
        }
        return (target>arr[mid])?mid+1:mid;
    }

    public static void main(String[] args) {
        Target obj=new Target();
        int[] arr={1,3,5,6};
        int target=4;
        System.out.println(obj.findIndex(arr,target));
    }
}
