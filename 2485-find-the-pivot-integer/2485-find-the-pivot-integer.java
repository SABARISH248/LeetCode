/*class Solution {
    public int fun(int n){
        int x=(n*(n+1))/2;
        return x;
    }
    
    public int pivotInteger(int n) {
        for(int i=n/2;i<=n;i++){
            int a= fun(i);
            int b=fun(n)-fun(i-1);
            if(a==b) return i;
        }
        return -1;
    }
}*/
class Solution {
    public int pivotInteger(int n) {
        int sum= n*(n+1)/2;
        double a= Math.sqrt(sum);

        if( a- Math.ceil(a)==0) return (int)a;
        else return -1;
    }
}