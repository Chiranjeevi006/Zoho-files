import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
public class ShortestPath {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the no of rows:");
        int row=sc.nextInt();
        System.out.println("Enter the no of Columns:");
        int col=sc.nextInt();
        int[][] arr=new int[row][col];
        System.out.println("Enter Array Values: ");
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        if(arr[0][0]==1||(arr[0][1]==1&&arr[1][0]==1)||(arr[row-1][col-2]==1&&arr[row-2][col-1]==1)||arr[row-1][col-1]==1){
            System.out.println(0);
            System.out.println("There is no valid path");
            return;
        }
        ArrayList<ArrayList<int[]>> ans=new ArrayList<>();
        int totalPaths=0;
        while(true){
            while(true){
                int count=0;
                for(int i=0;i<col;i++){
                    for(int j=0;j<row;j++){
                        if(arr[j][i]!=0){

                        }
                    }
                }
            }
        }
    }
}
