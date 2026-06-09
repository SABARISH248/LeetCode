class Solution {
    int f(int i,int j,String s,String t, int [][] dp){
            if(i<0 || j<0) return 0;
            if(dp[i][j]!=-1) return dp[i][j];
            if(s.charAt(i)==t.charAt(j)){
                return dp[i][j]=1+f(i-1,j-1,s,t,dp);
            }
            int left=f(i-1,j,s,t,dp);
            int right=f(i,j-1,s,t,dp);
            return dp[i][j]=Math.max(left,right);
        }
    public int longestCommonSubsequence(String text1, String text2) {
        int m=text1.length(),n=text2.length();
        int [][] dp=new int[m][n];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return f(m-1,n-1,text1,text2,dp);
    }
}