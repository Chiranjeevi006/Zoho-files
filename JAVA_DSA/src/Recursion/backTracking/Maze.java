package Recursion.backTracking;

import java.util.Arrays;

public class Maze {
    public static int possibleWithObstacles(int row,int col,int rowEnd,int colEnd,boolean[][] arr){
        if(row==rowEnd && col==colEnd){
            return 1;
        }
        if(row>rowEnd || col>colEnd || (arr[row][col]==false)){
            return 0;
        }
        int down=possibleWithObstacles(row+1, col, rowEnd, colEnd,arr);
        int up=possibleWithObstacles(row, col+1, rowEnd, colEnd,arr);
        return down+up;
    }

    public static void possibleWithObstaclesPath(String s,int row,int col,int rowEnd,int colEnd,boolean[][] arr){
        if(row==rowEnd && col==colEnd){
            System.out.print(s+" ");
            return;
        }
        if(row>rowEnd || col>colEnd || (arr[row][col]==false)){
            return;
        }
        possibleWithObstaclesPath(s+"D",row+1, col, rowEnd, colEnd,arr);
        possibleWithObstaclesPath(s+"S",row, col+1, rowEnd, colEnd,arr);
    }

    //Can go all sides Up,Down,Right,Left
    public static void goAllSides(String s,int row,int col,int rowEnd,int colEnd,boolean[][] arr){
        if(row==rowEnd && col==colEnd){
            System.out.print(s+" ");
            return;
        }
        if(row<0||col<0||row>rowEnd || col>colEnd||!arr[row][col]){
            return;
        }
        arr[row][col]=false;
        goAllSides(s+"D",row+1, col, rowEnd, colEnd,arr);
//        arr[row][col]=true;
//        arr[row][col]=false;
        goAllSides(s+"R",row, col+1, rowEnd, colEnd,arr);
//        arr[row][col]=true;
//        arr[row][col]=false;
        goAllSides(s+"L",row, col-1, rowEnd, colEnd,arr);
//        arr[row][col]=true;
//        arr[row][col]=false;
        goAllSides(s+"U",row-1, col, rowEnd, colEnd,arr);
        arr[row][col]=true;
    }

    public static void main(String[] args) {
//        boolean[][] arr=new boolean[3][3];
//        for(int i=0;i<arr.length;i++){
//            Arrays.fill(arr[i],true);
//        }
//        //Setting upstacles
//        arr[1][1]=false;
//        arr[2][1]=false;
//        System.out.println(possibleWithObstacles(0,0,2,2,arr));
//        possibleWithObstaclesPath("",0,0,2,2,arr);
        boolean[][] allSides={{true,true,true},{true,true,true},{true,true,true}};
        goAllSides("",0,0,2,2,allSides);
    }
}
