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
    public boolean isSymmetric(TreeNode root) {
        return check(root.left, root.right);
    }

    public boolean check(TreeNode ckm, TreeNode mkj){
        if(ckm== null && mkj== null) return true;
        if((ckm== null || mkj== null ) || ckm.val!= mkj.val ) return false;
        boolean lh= check(ckm.left, mkj.right);
        boolean rh= check(ckm.right, mkj.left);

        return lh&& rh;
    }
}