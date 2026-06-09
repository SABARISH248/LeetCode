/*class Solution {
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
    public int longestPalindromeSubseq(String s) {
        int m=s.length();
        String rev = new StringBuilder(s).reverse().toString();
        int [][] dp=new int[m][m];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return f(m-1,m-1,s,rev,dp);
    }
}*/

class Solution {
    int f(int i,int j,String s,int [][] dp){
            if(i==j) return 1;
            if(i>j) return 0;
            if(dp[i][j]!=-1) return dp[i][j];
            if(s.charAt(i)==s.charAt(j)){
                return dp[i][j]=2+f(i+1,j-1,s,dp);
            }
            int left=f(i+1,j,s,dp);
            int right=f(i,j-1,s,dp);
            return dp[i][j]=Math.max(left,right);
        }
    public int longestPalindromeSubseq(String s) {
        int m=s.length();
        int [][] dp=new int[m][m];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return f(0,m-1,s,dp);
    }
}