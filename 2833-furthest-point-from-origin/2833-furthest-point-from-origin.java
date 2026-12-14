class Solution {
    public int furthestDistanceFromOrigin(String moves) {
        int n=moves.length();
        int leftSum=0;
        int rightSum=0;
        for(int i=0;i<n;i++){
            if(moves.charAt(i)=='L' || moves.charAt(i)=='_'){
                leftSum+=1;
            }
            else{
                leftSum-=1;
            }
        }
        for(int i=0;i<n;i++){
            if(moves.charAt(i)=='R' || moves.charAt(i)=='_'){
                rightSum+=1;
            }
            else{
                rightSum-=1;
            }
            
        }
        return Math.max(leftSum,rightSum);
        
    }
}