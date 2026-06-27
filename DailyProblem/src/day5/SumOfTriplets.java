import java.util.Arrays;
import java.util.Scanner;
public class SumOfTriplets{
	public void threeSum(int[] arr,int target){
		Arrays.sort(arr);
		int n=arr.length;
		int left=0;
		int right=n-1;
		for(int i=0;i<n-2;i++){
			left=i+1;
			right=n-1;
			if(i>0 && arr[i]==arr[i-1]){
				continue;
			}
			while(left<right){
				int sum=arr[i]+arr[left]+arr[right];
				if(target==sum){
					System.out.println("["+arr[i]+", "+arr[left]+", "+arr[right]+"]");
					while(left<right && arr[left]==arr[left+1]){
						left++;
					}
					while(left<right && arr[right]==arr[right-1]){
						right--;
					}
					left++;
					right--;
				}
				else if(sum<target){
					left++;
				}
				else if(sum>target){
					right--;
				}
			}
		}
	}
	public static void main(String[] args){
		SumOfTriplets obj=new SumOfTriplets();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Array Size: ");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.println("Enter Array Elements: ");
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter target: ");
		int target=sc.nextInt();
		obj.threeSum(arr,target);
	}
}
