package Evelen;

public class LastWord {
    public int lastWordLength(String word){
        int count=0;
        int n=word.length();
        for(int i=n-1;i>=0;i--){
            if(word.charAt(i)==' '&&count==0){
                continue;
            }
            if(word.charAt(i)==' '&&count>0){
                return count;
            }
            if(word.charAt(i)!=' '){
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        LastWord obj=new LastWord();
        String word=" fly me to the moon ";
        System.out.println(obj.lastWordLength(word));
    }
}
