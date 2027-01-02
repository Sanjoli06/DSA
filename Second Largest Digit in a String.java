class Solution {
    public int secondHighest(String s) {
        int max=-1;
        int secMax=-1;
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                int num = ch - '0'; 
                if(num>max){
                    secMax=max;
                    max=num;
                }
                else if ( num<max && num>secMax){
                    secMax=num;
                }
            }
        }
        return secMax;
    }
}