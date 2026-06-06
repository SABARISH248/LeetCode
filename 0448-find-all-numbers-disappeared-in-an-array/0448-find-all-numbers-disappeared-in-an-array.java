class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> res = new ArrayList<>();
        int n= nums.length;
        int[] freq = new int[n+1];
        for(int i:nums){
            freq[i]++;
        }

        for(int i=1;i<=n;i++){
            if(freq[i]<1){
                res.add(i);
            }
        }
        return res;
    }
}