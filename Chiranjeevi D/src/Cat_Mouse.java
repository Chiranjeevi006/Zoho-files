import java.util.Scanner;
public class Cat_Mouse {
    public static String firstReach(int x,int y,int z){
        int a_Distance=Math.abs(x-z);
        int b_Distance=Math.abs(y-z);
        return (a_Distance<b_Distance)?"Cat A":(a_Distance>b_Distance)?"Cat B":"Mouse C";
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Cat A Position: ");
        int catA_Position=sc.nextInt();
        System.out.println("Enter Cat b Position: ");
        int catB_Position=sc.nextInt();;
        System.out.println("Enter Mouse Position: ");
        int mouse_Position=sc.nextInt();
        System.out.println(firstReach(catA_Position,catB_Position,mouse_Position));
    }
}
