package TicTacToe;

import java.util.Arrays;

public class Board {
    public void boardType(char[][] board){
        int n=board.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]=' ';
            }
        }
        new Strategy().gamePlay(n,board);
    }
    public void printBoard(char[][] board){
        int n=board.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(board[i][j]+" | ");
            }
            System.out.println();
        }
    }
}
