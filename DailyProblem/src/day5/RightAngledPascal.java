import java.util.Scanner;
public class  RightAngledPascal{
    public void trianglePatteren(int n){
          int[] prev=new int[1];
          for(int i=1;i<=n;i++){
              int[] arr=new int[i+1];
              for(int j=1;j<=i;j++){
                 if(i==j){
                     System.out.print(1+" ");
                     arr[j]=1;
                 }
                 else if(j==1){
                     System.out.print(j+" ");
                     arr[j]=1;
                 }
                 else{
                     arr[j]=prev[j]+prev[j-1];
                     System.out.print(arr[j]+" ");
                 }
              }
              System.out.println();
              prev=arr;
          }
    }
    public static void main(String[] args){
    	Scanner sc=new Scanner(System.in);
    	System.out.println("Enter the size of triangle: ");
    	int n=sc.nextInt();
      	RightAngledPascal obj=new RightAngledPascal();
      	obj.trianglePatteren(n);
    }
}
