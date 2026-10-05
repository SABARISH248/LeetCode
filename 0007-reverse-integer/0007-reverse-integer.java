class Solution {
    public int reverse(int x) {
        
        int n=1;
        if(x<=0) n=-1;
        x=x*n;
        long rev=0;
        while(x!=0){
            rev=rev*10+x%10;
            x/=10;
        }
        if (rev > Integer.MAX_VALUE || rev < Integer.MIN_VALUE) return 0;
        return (int)rev*n;
    }
}