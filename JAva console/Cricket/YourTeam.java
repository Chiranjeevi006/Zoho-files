package Cricket;
import java.util.Scanner;
public class YourTeam {
    Scanner sc=new Scanner(System.in);
    String[] myTeam=new String[11];
    public void myTeam11(){
        System.out.println("===Enter your team playing 11===");
        for(int i=0;i<11;i++){
            myTeam[i]=sc.nextLine();
        }
    }
    public void urTeam(){
        System.out.println("\n===Your team playing 11===");
        for(String a:myTeam){
            System.out.print(a+"  ");
        }System.out.println();
    }
}
