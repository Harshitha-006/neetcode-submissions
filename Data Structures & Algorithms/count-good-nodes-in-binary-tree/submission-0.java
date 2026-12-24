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
    int count=0;
    int maxval=Integer.MIN_VALUE;
    public int goodNodes(TreeNode root) {
        dfs(root,maxval);
        return count;
    }
    public void dfs(TreeNode root,int maxval) {
        if(root==null) return;
        if(root.val>=maxval) count++;
        maxval=Math.max(maxval,root.val);
        dfs(root.left,maxval);
        dfs(root.right,maxval);
    }
}
