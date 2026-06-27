package Recursion;
import java.util.*;
public class ValidParanthesis {
        public static List<String> generateParenthesis(int n) {
            List<String> list=new ArrayList<>();
            help(0,0,n,list,"");
            return list;
        }
        public static void help(int close,int open,int n,List<String> arr,String a){
            if(a.length()==2*n){
                arr.add(a);
                return;
            }
            if(open<n){

                help(close,open+1,n,arr,a+"(");
            }
            if(close<open){
                help(close+1,open,n,arr,a+")");
            }
        }

    public static void main(String[] args) {
        System.out.println(generateParenthesis(2));;
    }
}
