class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        int max=-1;
        int smax=-1;
        for(int i=0;i<n;i++){
            char ch =s.charAt(i);
            if(Character.isDigit(ch)){
                int num=ch-'0';
                if(num>max){
                    smax=max;
                    max=num;
                }
                else if(num>smax && num<max){
                    smax=num;
                }
            }
        }
        return smax;
        
    }
}