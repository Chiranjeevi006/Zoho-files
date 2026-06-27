package ten;

import java.util.ArrayList;

public class DailyProblem {
    public int[] productOfArrayBurut(int[] arr){
        int n=arr.length;
        int[] arr1=new int[n];
        int prev=1;
        int product=1;
        for(int i=0;i<n;i++){
            product=1;
            for(int j=i;j<n;j++){
                if(i==j){
                    continue;
                }
                product*=arr[j];
            }
            arr1[i]=prev*product;
            prev*=arr[i];
        }
        return arr1;
    }

    public int[] productOfArray(int[] arr){
        int n=arr.length;
        int[] arr1=new int[n];
        arr1[0]=1;
        for(int i=1;i<n;i++){
            arr1[i]=arr1[i-1]*arr[i-1];
        }
        int left=1;
        for(int i=n-1;i>=0;i--){
            arr1[i] *=left;
            left*=arr[i];
        }
        return arr1;
    }

    public String removeVowels(String word){
        int n=word.length();
        if(n==0){
            return word;
        }
        StringBuilder str=new StringBuilder();
        for(int i=0;i<n;){
            if(isVowel(word.charAt(i))){
                int start=i;
                while(i<n&&isVowel(word.charAt(i))){
                     i++;
                }
                int count=i-start;
                if(count>1){
                    str.append(word.substring(start,i));
                }
            }
            else{
                str.append(word.charAt(i));
                i++;
            }
        }
        return str.toString();
    }

    public String numberExpand(int num){
        StringBuilder str=new StringBuilder();
        int place=1;
        while(num!=0){
            int mod=num%10;
            if(mod!=0&&num>=10){
                int ans=mod*place;
                str.insert(0,ans);
                str.insert(0,"+");
            }
            else if(mod!=0){
                int ans=mod*place;
                str.insert(0,ans);
            }
            place*=10;
            num/=10;
        }
        return str.toString();
    }

    public boolean isVowel(char c){
        if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U'){
            return true;
        }
        return false;
    }

    public int extraElement(int[] arr1,int[] arr2){
        int n=arr1.length;
        int m=arr2.length;
        if(n==m){
            return -1;
        }
        int xor=0;
        for(int i:arr1){
            xor^=i;
        }
        for(int i:arr2){
            xor^=i;
        }
        int[] dummy=(n>m)?arr1:arr2;
        int len=(n>m)?n:m;
        int ans=0;
        for(int i=0;i<len;i++){
            if(dummy[i]==xor){
                ans=i;
            }
        }
        return ans;
    }

//    public ArrayList spiralOrder(int[][] arr){
//        int n=arr.length;
//        ArrayList<Integer> ans=new ArrayList<>();
//
//    }

}




//    public String removeVowels1(String word){
//        int n=word.length();
//        if(n==0){
//            return word;
//        }
//        StringBuilder str=new StringBuilder();
//        for(int i=0;i<n-1;i++){
//            if(i!=n-1&&)
//        }
//        return str.toString();
//    }