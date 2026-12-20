class Solution {
    public int[] frequencySort(int[] nums) {
        HashMap<Integer,Integer> mp=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
        }   

        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                int f1=mp.get(nums[i]);
                int f2=mp.get(nums[j]);
                if(f1>f2 || (f1==f2&& nums[i]<nums[j])){
                    int temp=nums[i];
                    nums[i]=nums[j];
                    nums[j]=temp;
                }
                
            }
        }
        return nums;
    }
}