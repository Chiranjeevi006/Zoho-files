import java.util.Scanner;
public class IncreaseOrder{
	public boolean oneSwapAtMost(int[] arr){
		int n=arr.length;
		int first=-1;
		int second=-1;
		for(int i=0;i<n-1;i++){
			if(arr[i]>arr[i+1]){
				if(first==-1){
					first=i;
				}
				else if(second==-1){
					second=i+1;
				}
				else{
					return false;
				}
			}
		}
		
		if(first==-1) return true;
		if(second==-1){
			second=first+1;
		}
		swap(arr,first,second);
		boolean ans=isIncrease(arr);
		return ans;
	}
	
	public void swap(int[] arr,int first,int second){
		int temp=arr[first];
		arr[first]=arr[second];
		arr[second]=temp;
	}
	
	public boolean isIncrease(int[] arr){
		int n=arr.length;
		for(int i=0;i<n-1;i++){
			if(arr[i]>=arr[i+1]){
				return false;
			}
		}
		return true;
	}
	
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the array size: ");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.println("Enter array elements: ");
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		IncreaseOrder obj=new IncreaseOrder();
		System.out.println(obj.oneSwapAtMost(arr));
	}
}
