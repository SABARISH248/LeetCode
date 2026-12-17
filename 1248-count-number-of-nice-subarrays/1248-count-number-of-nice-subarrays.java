class Solution {
    public int f(int[] nums,int k){
        int l=0,n=nums.length-1;
        int odd=0,count=0;
        for(int r=0;r<=n;r++){
            if(nums[r]%2==1) odd++;
            while(odd>k){
                if(nums[l]%2==1) odd--;
                l++;
            }
            count+=(r-l+1);
        }
        return count;
    }
    
    
    public int numberOfSubarrays(int[] nums, int k) {
        int f1=f(nums,k);
        if(k==0) return 0;
        int f2=f(nums,k-1);
        return f1-f2;
    }
}