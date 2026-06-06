class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;
        int[] res = new int[2];
        int[] freq = new int[n + 1];
        
        // Count frequency of each number
        for(int num : nums) {
            freq[num]++;
        }
        
        // Find duplicate (appears twice) and missing (appears zero times)
        for(int i = 1; i <= n; i++) {
            if(freq[i] == 2) {
                res[0] = i;  // duplicate
            }
            if(freq[i] == 0) {
                res[1] = i;  // missing
            }
        }
        
        return res;
    }
}
