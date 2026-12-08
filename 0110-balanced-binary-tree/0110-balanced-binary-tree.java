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
    public boolean isBalanced(TreeNode root) {
        if(root==null) return true;
        int left=height (root.left);
        int right=height (root.right);

        if(Math.abs(left-right)>1) return false;
        boolean lh= isBalanced(root.left);
        boolean rh= isBalanced(root.right);
        return lh&&rh;

    }

    public int height (TreeNode node){
        if(node==null) return 0;
        int lh=  height (node.left);
        int rh=  height (node.right);
        return 1+Math.max(lh, rh);
    }
    
}