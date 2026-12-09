class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> list = new ArrayList<>();
        HashMap<String,List<String>> map = new HashMap<>(); 
        for(String s : strs){
            int freq[] = new int[26];
            for(int i=0;i<s.length();i++){
                char ch = s.charAt(i);
                freq[ch-97]++; //only lowercase letters
            }
            String frequency = Arrays.toString(freq);

            map.putIfAbsent(frequency,new ArrayList<>()); //puts key val pair in map only if key does not already exist because otherwise it overwrites
            map.get(frequency).add(s);
        }
        for(List<String> l : map.values()){
            list.add(l);
        }
        return list;
    }
}
