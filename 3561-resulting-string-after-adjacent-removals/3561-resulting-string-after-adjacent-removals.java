class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        for(char ch:s.toCharArray()){
            
            if(sb.length()>0){
                int d=Math.abs(sb.charAt(sb.length()-1)-ch);
                if(d==1 || d==25){
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}