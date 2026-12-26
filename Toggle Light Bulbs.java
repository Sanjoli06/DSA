class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> ans=new ArrayList();
        boolean arr[]=new boolean[101];

        for(int b:bulbs){
            arr[b]=!arr[b];
        }

        for(int i=0; i<arr.length;i++){
            if(arr[i]) ans.add(i);
        }
        return ans;
    }
}