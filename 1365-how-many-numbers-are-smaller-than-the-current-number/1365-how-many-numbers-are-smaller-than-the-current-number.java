class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int n=nums.length,cnt=0;
        int[] res= new int[n];
        for(int i=0;i<n;i++){
            cnt=0;
            for(int j=0;j<n;j++){
                if(i==j) continue;
                if(nums[j]<nums[i]){
                    cnt++;
                }
            }
            res[i]=cnt;
        }
        return res;
    }
}