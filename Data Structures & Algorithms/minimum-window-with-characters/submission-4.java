class Solution {
    public String minWindow(String s, String t) {
        if(t.length() > s.length()) return "";
        if(t.length()==0) return s;
        HashMap<Character,Integer> tfreq = new HashMap<>();
        for(int i=0;i<t.length();i++){
            tfreq.put(t.charAt(i),tfreq.getOrDefault(t.charAt(i),0)+1);
        }
        HashMap<Character,Integer> sfreq = new HashMap<>();

        int required = tfreq.size();
        int formed=0;

        int l=0;
        int minLength = Integer.MAX_VALUE;
        int minStart = 0;
        for(int r=0;r<s.length();r++){
            char ch = s.charAt(r);
            sfreq.put(ch,sfreq.getOrDefault(ch,0)+1);
            if(tfreq.containsKey(ch)){
                if(sfreq.get(ch).intValue() == tfreq.get(ch).intValue()) formed++;
            }

            while(formed == required){
                if(r-l+1 < minLength){
                    minStart = l;
                    minLength = r-l+1;
                }
                char leftchar = s.charAt(l);

                sfreq.put(leftchar,sfreq.get(leftchar)-1);
                if(tfreq.containsKey(leftchar)){
                    if(sfreq.get(leftchar).intValue() <                 tfreq.get(leftchar).intValue())
                        formed--;
                }
                l++;
            }
        }
        return minLength==Integer.MAX_VALUE?"":s.substring(minStart,minStart+minLength);
    }
}