class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer>mpp=new HashMap<>();
        int len1=s.length();
        int len2=t.length();
        if(len1!=len2) return false;
        for(int i=0;i<len1;i++){
            char ch=s.charAt(i);
            mpp.put(ch,mpp.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<len2;i++){
            char ch=t.charAt(i);
            if(!mpp.containsKey(ch) || mpp.get(ch)==0) return false;
            mpp.put(ch,mpp.get(ch)-1);
        }
        return true;
    }
}