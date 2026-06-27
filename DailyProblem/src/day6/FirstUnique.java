import java.util.Scanner;
public class FirstUnique{
	public String uniqueVowel(String word){
		int[] freq=new int[26];
		for(char c:word.toCharArray()){
			freq[c-'a']++;
		}
		for(char c:word.toCharArray()){
			if(isVowel(c)){
				if(freq[c-'a']==1){
					return c+" ";
				}
			}
		}
		return "-1";
	}
	public boolean isVowel(char c){
		return (c=='a' || c=='e' || c=='i' || c=='o' || c=='u');
	}
	
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Word: ");
		String word=sc.nextLine();
		FirstUnique obj=new FirstUnique();
		System.out.println("The unique vowel is "+obj.uniqueVowel(word));
	}
}
