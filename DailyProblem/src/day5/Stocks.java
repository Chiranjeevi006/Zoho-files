public class Stocks{
	public int maxProfit(int[] prices){
		int maxProfit=0;
		int min=Integer.MAX_VALUE;
		int n=prices.length;
		for(int i:prices){
			if(i<min){
				min=i;
			}
			else{
				maxProfit=Math.max(maxProfit,(i-min));
			}
		}
		return maxProfit;
	}
	public static void main(String[] args){
		Stocks obj=new Stocks();
		int[] arr={7,1,5,3,6,4};
		System.out.println(obj.maxProfit(arr));
	}
}
