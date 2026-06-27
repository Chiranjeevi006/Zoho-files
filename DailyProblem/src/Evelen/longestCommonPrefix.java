package Evelen;

public class longestCommonPrefix {
    public String longestCommonElements(String[] arr){
        int n=arr.length;
        int wordLen=arr[0].length();
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<wordLen;i++){
            char c=arr[0].charAt(i);
            for(int j=1;j<n;j++){
                if(i>arr[j].length()||c!=arr[j].charAt(i)){
                    return ans.toString();
                }
            }
            ans.append(c);
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        String[] arr={"hi1i","hiik","hiiok"};
        longestCommonPrefix obj=new longestCommonPrefix();
        System.out.println(obj.longestCommonElements(arr));
    }
}
