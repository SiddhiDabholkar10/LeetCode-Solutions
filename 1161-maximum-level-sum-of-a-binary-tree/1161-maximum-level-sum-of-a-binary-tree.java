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
    public int maxLevelSum(TreeNode root) {
        if(root==null) return 0;
        int maxSum = Integer.MIN_VALUE;
        int maxLevel = 1;
        int level = 1;
        Queue<TreeNode> todo = new ArrayDeque<>();
        todo.add(root);
        while(!todo.isEmpty()){
            int todoSize = todo.size();
            int sum = 0;
            for(int i=0;i<todoSize;i++){
                TreeNode node = todo.poll();
                if(node.left!=null) todo.add(node.left);
                if(node.right!=null) todo.add(node.right);
                sum += node.val;
            }
            if(sum> maxSum){
                maxSum = sum;
                maxLevel = level;
            }
            level ++;
        }
        return maxLevel; 
    }
}