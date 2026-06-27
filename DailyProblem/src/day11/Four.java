import java.util.Scanner;
public class Four{
	public String reorganizeString(String s) {
        	int n=s.length();
        	int[] freq=new int[26];
        	int maxFreq=0;
        	int maxIndex=-1;
        	for(char c:s.toCharArray()){
            		freq[c-'a']++;
            		if(freq[c-'a']>=maxFreq){
                		maxIndex=c-'a';
                		maxFreq=freq[c-'a'];
            		}
        	}
        	
        	if(maxFreq>(n+1)/2){
            		return "";
        	}
        	int index=0;
        	char[] arr=new char[n];
        	while(freq[maxIndex]!=0){
            		arr[index]=(char)(maxIndex+'a');
            		index+=2;
            		freq[maxIndex]--;
        	}
        	for(int i=0;i<26;i++){
            		while(freq[i]>0){
                		if(index>=n){
                    			index=1;
                		}
                		arr[index]=(char)(i+'a');
                		index+=2;
                		freq[i]--;
            		}
        	}
        	return new String(arr);
    	}
    	public static void main(String[] args){
    		Scanner sc=new Scanner(System.in);
    		System.out.println("Enter the word: ");
    		String s=sc.nextLine();
    		Four obj=new Four();
    		System.out.println(obj.reorganizeString(s));
    	}
}
