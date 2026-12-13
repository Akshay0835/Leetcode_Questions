class Solution {
    public String replaceDigits(String s) {
        char prev=s.charAt(0);
        String ans=""+prev;
        for(int i=1;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int num=ch-'0';
                ans=ans+(char)(prev+num);
                prev=(char)(prev+num);
            }
            else{
                ans+=ch;
                prev=ch;
            }
        }
        return ans;
    }
}