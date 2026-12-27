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
    int maxLength = 0;
    public int dfs(TreeNode node){
        if(node == null) return 0;
        int leftChildPath = dfs(node.left);
        int rightChildPath = dfs(node.right);
        int leftPath = 0;
        int rightPath = 0;
        if(node.left!=null && node.left.val == node.val)   leftPath = leftChildPath + 1;
        if(node.right!=null && node.right.val == node.val)   rightPath = rightChildPath + 1;
        maxLength = Math.max(maxLength, leftPath + rightPath);

        return Math.max(leftPath, rightPath);
    }
    public int longestUnivaluePath(TreeNode root) {
        dfs(root);
        return maxLength;

    }
}