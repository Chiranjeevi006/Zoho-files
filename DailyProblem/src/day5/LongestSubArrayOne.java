public class LongestSubArrayOne{
	public int longestSubarray(int[] arr){
		int n=arr.length;
		int maxCount=0;
		int right=0;
		int left=0;
		int zeroCount=0;
		for(right=0;right<n;right++){
			if(arr[right]==0){
				zeroCount++;
			}
			while(zeroCount>1){
				if(arr[left]==0){
					zeroCount--;
				}
				left++;
			}
			maxCount=(maxCount>(right-left))?maxCount:((right-left));
		}
		return maxCount;
	}
	public static void main(String[] args){
		int[] arr={0,1,1,1,0,1,1,0,1};
		LongestSubArrayOne obj=new LongestSubArrayOne();
		System.out.println(obj.longestSubarray(arr));
	}
}
