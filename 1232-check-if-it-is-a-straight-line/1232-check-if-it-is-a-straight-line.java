class Solution {
    public boolean checkStraightLine(int[][] c) {
        Arrays.sort(c,(a,b)-> a[0]-b[0]);
        int d1=c[1][0]-c[0][0];
        int d2=c[1][1]-c[0][1];
        for(int i=2;i<c.length;i++){
            int diff1=c[i][0]-c[i-1][0];
            int diff2=c[i][1]-c[i-1][1];
            if(diff1*d2!=diff2*d1) return false;
        }
        return true;
    }
}