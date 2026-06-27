import java.util.Scanner;
public class Unique{
	public int uniqueueDigit(long num){
		int[] arr=new int[10];
		long copy=num;
		int digit=0;
		while(copy!=0){
			int mod=(int)(copy%10);
			arr[mod]+=1;
			digit++;
			copy/=10;
		}
		//int ans=-1;
		while(digit!=0){
			long divisor=(pow(digit));
			int check=(int) (num/divisor);
			if(arr[check]==1){
				return check;
			}
			num%=divisor;
			digit--;
			//num/=10;
		}
		return -1;
	}
	public long pow(int digit){
		long pow=1;
		while(digit>1){
			pow=pow*10;
			digit--;
		}
		return pow;
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number: ");
		long num=sc.nextLong();
		Unique obj=new Unique();
		System.out.println(obj.uniqueueDigit(num));
	}
}
