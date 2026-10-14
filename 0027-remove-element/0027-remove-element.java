import java.util.*;
class Solution {
    public int removeElement(int[] nums, int val) {
        ArrayList<Integer> list1 = new ArrayList<>();
        for (int num : nums) {
            if (num == val) {
                continue;
            }
            list1.add(num);
        }
        for (int i = 0; i < list1.size(); i++) {
            nums[i] = list1.get(i);
        }
        return list1.size();
    }
}