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
    int prev=0;
    public int kthSmallest(TreeNode root, int k) {
        if(root==null) return -1;
        int leftans;
        int rightans;
        if(root.left!=null) {
            leftans=kthSmallest(root.left,k);
            if(leftans!=-1) return leftans;
        }
        prev++;
        if(prev==k) {
            return root.val;
        }
        if(root.right!=null) {
            rightans=kthSmallest(root.right,k);
            if(rightans!=-1) return rightans;
        }
        return -1;
    }
}