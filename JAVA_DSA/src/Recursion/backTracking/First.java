package Recursion.backTracking;

import java.util.ArrayList;
import java.util.Arrays;

public class First {
//   This code gives error because count is not increasing as it is passed by value and not by reference.
//    public static void possibleForLast(int currRow,int currCol,int rowEnd,int colEnd,int count){
//        if(currRow==rowEnd && currCol==colEnd){
//            count++;
//            System.out.println(count);
//            return;
//        }
//        if(currRow>rowEnd || currCol>colEnd){
//            return;
//        }
//        possibleForLast(currRow+1, currCol, rowEnd, colEnd, count);
//        possibleForLast(currRow, currCol+1, rowEnd, colEnd, count);
//
//    }

    public static int possibleForLast(int currRow,int currCol,int rowEnd,int colEnd){
        if(currRow==rowEnd && currCol==colEnd){
            return 1;
        }
        if(currRow>rowEnd || currCol>colEnd){
            return 0;
        }
        int down=possibleForLast(currRow+1, currCol, rowEnd, colEnd);
        int up=possibleForLast(currRow, currCol+1, rowEnd, colEnd);
        return down+up;
    }

    public static void possibleForLastPath(String s,int currRow, int currCol, int rowEnd, int colEnd,ArrayList<String> path){
        if(currRow==rowEnd && currCol==colEnd){
            path.add(s);
        }
        if(currRow>rowEnd || currCol>colEnd){
            return;
        }
        possibleForLastPath(s+"r ",currRow+1, currCol, rowEnd, colEnd,path);
        possibleForLastPath(s+"d ",currRow ,currCol+1, rowEnd, colEnd,path);
        //return down+up;
    }

    //Memoization
    public static int possibleForLast_DP(int currRow,int currCol,int rowEnd,int colEnd,int[][] dp){
        if(currRow==rowEnd && currCol==colEnd){
            return 1;
        }
        if(currRow>rowEnd || currCol>colEnd){
            return 0;
        }
        if(dp[currRow][currCol]!=-1){
            return dp[currRow][currCol];
        }
        int down=possibleForLast_DP(currRow+1, currCol, rowEnd, colEnd,dp);
        int up=possibleForLast_DP(currRow, currCol+1, rowEnd, colEnd,dp);
        dp[currRow][currCol]=down+up;
        return dp[currRow][currCol];
    }

    public static int possibleForLastDiaGonal(int currRow,int currCol,int rowEnd,int colEnd){
        if(currRow==rowEnd && currCol==colEnd){
            return 1;
        }
        if(currRow>rowEnd || currCol>colEnd){
            return 0;
        }
        int down=possibleForLastDiaGonal(currRow+1, currCol, rowEnd, colEnd);
        int up=possibleForLastDiaGonal(currRow, currCol+1, rowEnd, colEnd);
        int diagonal=possibleForLastDiaGonal(currRow+1, currCol+1, rowEnd, colEnd);
        return down+up+diagonal;
    }

    public static void possibleForLastDiaGonalPath(String s,int currRow,int currCol,int rowEnd,int colEnd){
        if(currRow==rowEnd && currCol==colEnd){
            System.out.print(s+" ");
        }
        if(currRow>rowEnd || currCol>colEnd){
            return;
        }
        possibleForLastDiaGonalPath(s+"V",currRow+1, currCol, rowEnd, colEnd);
        possibleForLastDiaGonalPath(s+"H",currRow, currCol+1, rowEnd, colEnd);
        possibleForLastDiaGonalPath(s+"D",currRow+1, currCol+1, rowEnd, colEnd);
    }

    public static void main(String[] args) {
        System.out.println(possibleForLast(0,0,2,2));
        ArrayList<String> path=new ArrayList<>();
        possibleForLastPath("",0,0,2,2,path);
        System.out.println(path);
        int[][] dp=new int[3][3];
        for(int i=0;i<3;i++){
            Arrays.fill(dp[i],-1);
        }
        System.out.println(possibleForLast_DP(0,0,2,2,dp));
        System.out.println(Arrays.deepToString(dp));
        System.out.println("Its for diagonal also: "+possibleForLastDiaGonal(0,0,2,2));
        possibleForLastDiaGonalPath("",0,0,2,2);
    }
}
