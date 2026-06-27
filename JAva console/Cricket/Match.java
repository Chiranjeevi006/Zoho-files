package Cricket;

import java.util.Scanner;
import java.util.Random;

public class Match {
    public void startMatch() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no of overs: ");
        int overs = sc.nextInt();
        sc.nextLine();
        System.out.println(overs + " Overs per Team");
        cointoss toss = new cointoss();
        YourTeam my=new YourTeam();
        my.myTeam11();
        my.urTeam();
        OppositeTeam opp=new OppositeTeam();
        opp.opposite11();
        if(toss.youBat){
            MyTeamBatting bat=new MyTeamBatting();
            System.out.println("My batting");
        }
        else if(toss.oppositeBat){
            OppositeTeamBatting bat=new OppositeTeamBatting();
            System.out.println("Opposite batting");
        }
    }
}
