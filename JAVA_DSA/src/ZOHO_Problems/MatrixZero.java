package ZOHO_Problems;

import java.util.ArrayList;

/*
 You are given a 2-dimensional grid of size m × n, containing integer values.
Whenever a cell contains the value 0, every element in that cell’s entire row and entire column must be updated to 0 as well.

Note:
The transformation must be applied directly on the same grid — no additional 2D array may be created to store the result.
*/
import java.util.*;
public class MatrixZero {
    public static void main(String[] args) {
        int[][] arr={{1, 0, 1, 1, 1},
                {1, 1, 1, 1, 1},
                {1, 1, 1, 1, 1}};
        List<List<Integer>> zeroPos=new ArrayList<>();
        int n=arr.length;
        int m=arr[0].length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(arr[i][j]==0){
                    zeroPos.add(Arrays.asList(i,j));
                }
            }
        }
        int size=zeroPos.size();
        for(int i=0;i<size;i++){
            int row=zeroPos.get(i).get(0);
            int col=zeroPos.get(i).get(1);
            for(int j=0;j<m;j++){
                arr[row][j]=0;
            }
            for(int k=0;k<n;k++){
                arr[k][col]=0;
            }
        }
        System.out.println(Arrays.deepToString(arr));
    }
}
