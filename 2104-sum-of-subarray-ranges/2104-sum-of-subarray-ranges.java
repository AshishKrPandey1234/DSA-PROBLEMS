class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long totalSum=0;
        for(int i=0;i<n;i++){
            long sum=0;
            int min=nums[i];
            int max=nums[i];
            for(int j=i;j<n;j++){
                min=Math.min(min,nums[j]);
                max=Math.max(max,nums[j]);
                int diff=max-min;
                sum+=diff;
            }
            totalSum+=sum;
        }
        return totalSum;
    }
}