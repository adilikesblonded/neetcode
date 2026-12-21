class Solution {

    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length()) return false;
        int freq1[] = new int[26];
        for(int i=0;i<s1.length();i++){
            freq1[s1.charAt(i)-97]++;
        }
        int start=0,end=s1.length()-1;
        while(end<s2.length()){
            int freq2[] = new int[26];
            for(int i=start;i<=end;i++){
                freq2[s2.charAt(i)-97]++;
            }
            if(Arrays.equals(freq1,freq2)) return true;
            start++;end++;
        }
        return false;
    }
}
