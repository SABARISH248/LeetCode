class Solution {
    public int fun(int n){
        int x=(n*(n+1))/2;
        return x;
    }
    
    public int pivotInteger(int n) {
        for(int i=0;i<=n;i++){
            int a= fun(i);
            int b=fun(n)-fun(i-1);
            if(a==b) return i;
        }
        return -1;
    }
}