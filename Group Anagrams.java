class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map=new HashMap();
        for(String s: strs){
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);

            if(map.containsKey(sorted)){
                map.get(sorted).add(s);
            }
            else{
                map.put(sorted,new ArrayList<>(Arrays.asList(s)));
            }
        }

        List<List<String>> ans=new ArrayList();
        for(String k:map.keySet()){
            ans.add(map.get(k));
        }
        return ans;
    }
}