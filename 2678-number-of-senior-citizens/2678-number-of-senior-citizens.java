class Solution {
    public int countSeniors(String[] s) {
        int cnt=0;
        for(String str:s){
        char[] c = str.toCharArray();
        
        
            int n1=c[c.length-4]-'0';
            int n2=c[c.length-3]-'0';
            if((n1*10+n2)>60) cnt++;

        }
        
        return cnt;
    }
}