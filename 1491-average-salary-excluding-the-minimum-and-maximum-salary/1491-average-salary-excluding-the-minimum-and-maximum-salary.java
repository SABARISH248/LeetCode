class Solution {
    public double average(int[] s) {
        int mini=Integer.MAX_VALUE;
        int maxi=Integer.MIN_VALUE;
        for(int i=0;i<s.length;i++){
            maxi=Math.max(maxi,s[i]);
            mini=Math.min(mini,s[i]);
        }
        double sum=0;
        double c=0;
        for(int i=0;i<s.length;i++){
            if(s[i]!=maxi && s[i]!=mini){
             sum+=s[i];
             c++;
            }
        }
        return sum/c;

    }
}