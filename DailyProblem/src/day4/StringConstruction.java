package day4;

import java.util.Scanner;

public class StringConstruction {
    public boolean canConstruct(String a, String b) {
        if(a.length()>b.length()){
            return false;
        }
        int[] arr=new int[26];
        for(char c:b.toCharArray()){
            arr[c-'a']++;
        }
        for(char c:a.toCharArray()){
            if(arr[c-'a']==0) return false;
            arr[c-'a']--;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the a: ");
        String a=sc.nextLine();
        System.out.println("Enter the b: ");
        String b=sc.nextLine();
        StringConstruction obj=new StringConstruction();
        System.out.println(obj.canConstruct(a,b));
    }
}
