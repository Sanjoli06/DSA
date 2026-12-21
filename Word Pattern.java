class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] arr=s.split(" ");
        HashMap<Character,String> map=new HashMap();

        if(pattern.length() !=arr.length){
            return false;
        }

        for(int i=0;i<arr.length;i++){
            char ch=pattern.charAt(i);
            String st=arr[i];

            if(map.containsKey(ch)){
                String val=map.get(ch);
                if(!(val.equals(arr[i]))) return false;
            }
            else if(map.containsValue(st)) return false;
            map.put(ch,st);
        }
        return true;
    }
}