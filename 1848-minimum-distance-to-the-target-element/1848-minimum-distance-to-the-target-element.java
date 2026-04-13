class Solution {
    public int getMinDistance(int[] nums, int target, int start) {
        int minDistance = Integer.MAX_VALUE;
        
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                // Use Math.abs() to fix the compile error
                int currentDistance = Math.abs(i - start);
                
                // Track the smallest distance found so far
                if (currentDistance < minDistance) {
                    minDistance = currentDistance;
                }
            }
        }
        
        return minDistance;
    }
}