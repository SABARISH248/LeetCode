class Solution {
    void f(int i, int target, List<Integer> temp, int[] candidates, List<List<Integer>> ans){
        if(i == candidates.length){
            if(target == 0){
                ans.add(new ArrayList<>(temp));
            }
            return;
        }
        // Skip current element
        f(i+1, target, temp, candidates, ans);
        // Include current element if possible (allows reuse)
        if(candidates[i] <= target){
            temp.add(candidates[i]);
            f(i, target - candidates[i], temp, candidates, ans);
            temp.remove(temp.size() - 1);
        }
    }
    
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        f(0, target, temp, candidates, ans);
        return ans;
    }
}
