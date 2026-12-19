class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i=0;
        int n=s.length();
        for(String word: words){
            for(int j=0;j<word.length();j++){
                if(i<n && word.charAt(j)==s.charAt(i)){
                    ++i;
                }else{
                    return false;
                }
            }
            if(i==n){
                return true;
            }
        }
        return false;
    }
}