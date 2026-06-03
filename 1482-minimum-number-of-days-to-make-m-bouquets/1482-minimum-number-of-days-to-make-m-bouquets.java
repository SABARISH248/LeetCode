class Solution {
    int f(int day,int[] arr,int k){
        int flowers=0,b=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<=day){
                flowers++;
                if(flowers==k){
                    b++;
                    flowers=0;
                }
            }
            else flowers=0;
        }
        return b;
    }
    public int minDays(int[] b, int m, int k) {
        if((long)m*k>b.length) return -1;
        int maxi=0;
        for(int i=0;i<b.length;i++){
            maxi=Math.max(maxi,b[i]);
        }
        int l=1,h=maxi;
        while(l<=h){
            int mid = (l+h)/2;
            int bouquet = f(mid,b,k);
            if(bouquet<m){
                l=mid+1;
            }
            else h=mid-1;
        }
        return l;
    }
}