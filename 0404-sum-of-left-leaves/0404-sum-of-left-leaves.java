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
    
    public int sumOfLeftLeaves(TreeNode root) {
        
        return ckm(root, false);
    }
    public int  ckm(TreeNode root , boolean check) {
        if(root == null) return 0;

        // Check if current node is a leaf
        if(root.left == null && root.right == null ) {
            
            return (check==true)? root.val : 0;
        }

        int left =ckm(root.left, true);
        int right = ckm(root.right, false);
        return left+ right;
    }
}