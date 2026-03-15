class Solution {
    public int[] twoSum(int[] nums, int target) {
      int[] res =new int[2];
        Map<Integer,Integer> hm= new HashMap();
        for(int i=0;i<nums.length;i++){
            int b=target-nums[i];
            if(hm.containsKey(b)){
                res[0]=hm.get(b)+1;
                res[1]=i+1;
                return res;
            }
            else hm.put(nums[i],i);
        }
        return res;  
    }
}