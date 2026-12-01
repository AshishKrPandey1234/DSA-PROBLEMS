class Solution {
    public int firstUniqChar(String s) {
        HashMap<Character,Integer>mpp=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            mpp.put(ch,mpp.getOrDefault(ch,0)+1);
        }
        for(int j=0;j<s.length();j++){
            char ch=s.charAt(j);
            if(mpp.get(ch)==1) return j;
        }
        return -1;
    }
}