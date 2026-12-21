class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        //if(s.length()==0) return 0;
        int start=0,end=0;
        int maxLength=0;
        int highestFreq=0;
        while(end<s.length()){
            map.put(s.charAt(end),map.getOrDefault(s.charAt(end),0)+1);
            for(int freq: map.values()){
                highestFreq=Math.max(freq,highestFreq);
            } 

            int replacements = end - start + 1 - highestFreq; //window size - highest freq
            // characters that arent the most frequent get replaced

            if(replacements > k){
                map.put(s.charAt(start),map.get(s.charAt(start))-1);
                start++;
            } 
            else{
                int length=end-start+1;
                maxLength = Math.max(maxLength,length);
            }
            end++;
        }
        return maxLength;
    }
}
