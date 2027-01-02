class Solution {
    public int longestValidSubarray(int[] nums) {
        int maxLen=0;
        for(int i=0;i<nums.length;i++){
            long sum=0;
            HashSet<Integer>list=new HashSet<>();
            for(int j=i;j<nums.length;j++){
                list.add(nums[j]);
                sum+=nums[j];
                if((int)(sum%(j-i+1))==0 && (!list.contains((int)(sum/(j-i+1)))))
                    maxLen=Math.max(maxLen,j-i+1);
            }
        }
        return maxLen;
    }
}