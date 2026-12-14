class Solution {
    public boolean isIsomorphic(String s, String t) {
        if(s.length() !=t.length()) return false;

        HashMap<Character,Character> map=new HashMap();

        for(int i=0;i<s.length();i++){
            char k=s.charAt(i);
            char v=t.charAt(i);
            if(map.containsKey(k)){
                char ch=map.get(k);
                if(ch!=v) return false;
            }
            else if(map.containsValue(v)){
                return false;
            }
            map.put(k,v);
        }
        return true;
    }
}