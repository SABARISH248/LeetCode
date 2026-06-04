class Solution {
    public int f(int cap, int[] w){
        int d=1,curr_wt=0;

        for(int i=0;i<w.length;i++){
            curr_wt+=w[i];
            if(curr_wt>cap){
                d++;
                curr_wt=w[i];
            }
        }
        return d;
    }
    public int shipWithinDays(int[] w, int days) {
        int low = Integer.MIN_VALUE , high =0;

        for(int i=0;i<w.length;i++){
            high+=w[i];
            low = Math.max(low,w[i]);            
        }

        while(low<=high){
            int mid = (low+high)/2;

            int d = f(mid,w);
            if(d> days){
                low= mid+1;
            }else{
                high = mid-1;
            }
        }
        return low;
    }
}
