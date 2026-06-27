package TicTacToe;

public class Game {
    Game(){
        gameIntro();
    }
    public void gameIntro(){
        System.out.println("\n----Welcome to \"Tic Tac Toe\" game----");
        System.out.println("\nRules: \nPlayer-1 is \"X\" and Player-2 is \"O\"\n");
        gameStart();
    }

    public void gameStart(){
        int n=3;
        char[][] board=new char[n][n];
        new Board().boardType(board);
    }
}
