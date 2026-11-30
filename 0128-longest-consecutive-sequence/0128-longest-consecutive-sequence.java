class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer>values=new HashSet<>();
        for(int value:nums){
            values.add(value);
        }
        int longestLen=0;
        for(int value:values){
            if(values.contains(value-1)) continue;
            int currLen=1;
            int nextVal=value+1;
            while(values.contains(nextVal)){
                currLen++;
                nextVal++;
            }
            longestLen=Math.max(longestLen,currLen);
        }
        return longestLen;
    }
}