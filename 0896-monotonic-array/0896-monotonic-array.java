class Solution {
    public boolean isMonotonic(int[] nums) {
        boolean incre=true;
        boolean decre=true;
        int n=nums.length,cnt=0;
        for(int i=0;i<n-1;i++){
            if(nums[i]<nums[i+1]) decre=false;
            if(nums[i]>nums[i+1]) incre=false;
        }
        return incre|| decre;
    }
}