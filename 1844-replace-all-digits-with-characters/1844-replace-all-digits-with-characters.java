class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                char prev=s.charAt(i-1);
                sb.append((char)(prev+(ch-'0')));
            }else{
                sb.append(ch);

            }
        }
        return sb.toString();
    }
}