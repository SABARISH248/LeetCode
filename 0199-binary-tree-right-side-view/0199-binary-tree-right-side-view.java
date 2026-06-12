/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        TreeNode node;
        List<Integer> temp = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();

        if(root==null) return temp;
        
        q.offer(root);
        while(!q.isEmpty()){
            
            int ele = q.size();

            for(int i=0;i<ele;i++){
                node = q.poll();
                if(i==ele-1){
                temp.add(node.val);
                }
                if(node.left!=null) q.offer(node.left);
                if(node.right!=null) q.offer(node.right);
            }

           
        }

        return temp;
    }
}
