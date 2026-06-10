class Solution {
    public int arraySign(int[] nums) {
        int negCount = 0;
        
        for(int num : nums) {
            if(num == 0) return 0;      // Zero product
            if(num < 0) negCount++;     // Count negatives
        }
        
        // Odd negatives = negative product, even negatives = positive product
        return (negCount % 2 == 0) ? 1 : -1;
    }
}
