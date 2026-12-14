class Solution {
    public boolean isPalindrome(String s) {
        boolean flag=true;
        s=s.toLowerCase().trim();
        String str="";
        for(int i=0;i<s.length();i++){
            if(Character.isLetterOrDigit(s.charAt(i)))str+=s.charAt(i);
        }
        if(str.length()==1)return true;
        if(str.length()==0)return true;
        int l=0,r=str.length()-1;
        while(l<r){
            if(str.charAt(l)!=str.charAt(r)){
                flag=false;
                break;
            }
            l++;
            r--;
        }
        return flag;
    }
}
