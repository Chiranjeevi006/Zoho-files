package TicTacToe;

import java.util.Scanner;

public class Strategy {
    public void gamePlay(int n,char[][] board){
        Board b=new Board();
        Validation valid=new Validation();
        char player='X';
        boolean gameOver=false;
        b.printBoard(board);
        Scanner sc=new Scanner(System.in);
        int num=1;
        int movesLeft=n*n;
        while((!gameOver)&&movesLeft>0){
            System.out.println("Player "+num+" Enter the Row: ");
            int row=valid.rowCol(n);
            System.out.println("Player "+num+" Enter column: ");
            int col=valid.rowCol(n);
            if(board[row][col]==' '){
                board[row][col]=player;
                gameOver=isWinning(board,n,player);
                if(gameOver){
                    b.printBoard(board);
                    System.out.println("\n \nPlayer "+num+" won the match");
                    return;
                }
                player=(player=='X')?'O':'X';
                num=(player=='X')?1:2;
            }
            else{
                System.out.println("You enterd position is all ready filled");
                System.out.println("Enter again: ");
            }
            b.printBoard(board);
            movesLeft--;
        }
        System.out.println("Match drawn......!");
    }
    public boolean isWinning(char[][] board,int n,char player){

        for(int row=0;row<n;row++){
            boolean ans=false;
            for(int col=0;col<n;col++){
                if(board[row][col]==player){
                    ans=true;
                }
                else{
                    ans=false;
                    break;
                }
            }
            if(ans){
                return true;
            }
        }

        for(int row=0;row<n;row++){
            boolean ans=false;
            for(int col=0;col<n;col++){
                if(board[col][row]==player){
                    ans=true;
                }
                else{
                    ans=false;
                    break;
                }
            }
            if(ans){
                return true;
            }
        }
        int count=0;
        for(int i=0;i<n;i++){
            if(board[i][i]==player){
                count++;
            }
        }
        if(count==n){
            return true;
        }

        int count1=0;
        for(int i=n-1;i>=0;i--){
            if(board[n-i-1][i]==player){
                count1++;
            }
        }
        if(count1==n){
            return true;
        }
        return false;
    }
}
