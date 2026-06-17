class Solution {
    public boolean judgeCircle(String m) {
        char[] moves = m.toCharArray();
        int n=0,n1=0;
        for(int i=0;i<moves.length;i++){
            if(moves[i]=='U') n+=1;
            if(moves[i]=='D') n-=1;
            if(moves[i]=='L') n1+=1;
            if(moves[i]=='R') n1-=1;
        }
        return n==0&&n1==0;
    }
}