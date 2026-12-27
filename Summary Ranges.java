class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> ans=new ArrayList();
        if(nums.length==0) return ans;
        int s=0;
        int e=0;
        while(e<nums.length-1){
            if(nums[e]==nums[e+1]-1){
                e++;
            }
            else{
                StringBuilder sb=new StringBuilder();
                sb.append(String.valueOf(nums[s]));
                if(s!=e){
                    sb.append("->");
                    sb.append(String.valueOf(nums[e]));
                }
                ans.add(sb.toString());
                s=e+1;
                e++;
            }
        }
        if(s!=e){
           StringBuilder sb=new StringBuilder();
                sb.append(String.valueOf(nums[s]));
                sb.append("->");
                sb.append(String.valueOf(nums[e]));
                ans.add(sb.toString());
        }
        else{
            String l=String.valueOf(nums[e]);
            ans.add(l);
        }

        return ans;
    }
}