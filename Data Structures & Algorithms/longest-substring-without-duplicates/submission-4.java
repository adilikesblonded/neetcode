class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer> map = new HashMap<>();//xyzy
        if(s.length()==0) return 0;
        if(s.length()==1) return 1;
        int l=0;int r=1;
        int maxLength=0;
        map.put(s.charAt(l),0);
        while(r<s.length()){
            int length;
            if(!map.containsKey(s.charAt(r))){
                map.put(s.charAt(r),r);
                length=r-l+1;
            }
            else{
                l=Math.max(l,map.get(s.charAt(r))+1);
                map.put(s.charAt(r),r);
                length=r-l+1;
            }
            maxLength=Math.max(length,maxLength);
            r++;
        }
        return maxLength;
    }
}
