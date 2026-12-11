class Solution {

    public String encode(List<String> strs) {
        String encoded="";
        for(String s:strs){
            int len = s.length();
            encoded+=(Integer.toString(len));
            encoded+="#";
            encoded+=s;
        }
        return encoded;
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        int i=0;
        while(i<str.length()){
            String num="";
            while(str.charAt(i) != '#'){
                num+=str.charAt(i);
                i++;
            }

            int len = Integer.parseInt(num);
            
            i++; //skip the hash

            String decoded = str.substring(i,i+len);

            list.add(decoded);
            i+=len;
        }
        return list;
    }
}
