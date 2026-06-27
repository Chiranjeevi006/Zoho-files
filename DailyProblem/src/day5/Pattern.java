import java.util.Scanner;
public class Pattern{
	public void printPattern(int n){
		for(int i=0;i<n;i++){
			for(int j=0;j<n;j++){
				int min=Math.min((Math.min(i,j)),(Math.min((n-i-1),(n-j-1))));
				System.out.print(n-min);
			}
			System.out.println();
		}
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter n: ");
		int n=sc.nextInt();
		Pattern obj=new Pattern();
		obj.printPattern(n);
	}
}
