package Twelve;
import java.util.HashMap;
public class Pattern {
    public boolean wordPattern(String pattern, String s) {
        int n=pattern.length();
        int m=s.length();
        HashMap<Character,String> map=new HashMap<>();
        String[] arr=s.split(" ");
        if(n!=arr.length){
            return false;
        }
        for(int i=0;i<n;i++){
            char ca=pattern.charAt(i);
            if(!map.containsKey(ca)){
                if(map.containsValue(arr[i])){
                    return false;
                }
                map.put(ca,arr[i]);
            }
            else if(map.containsKey(ca)){
                if(!map.get(ca).equals(arr[i])){
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String pattern="abba";
        String word="dog cat cat dog";
        Pattern obj=new Pattern();
        System.out.println(obj.wordPattern(pattern,word));
    }
}
