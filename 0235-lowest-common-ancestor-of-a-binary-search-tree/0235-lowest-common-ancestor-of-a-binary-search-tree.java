/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) return null;
        if( p== q) return p;

        if( root== p || root== q) return root;
        boolean lft= helper(  root.left,  p);
        boolean rht= helper(  root.right,  q);

        if(lft ==  rht) return root;

        if (lft == true && rht == false) return lowestCommonAncestor(root.left, p, q);

        // dono right mein -> rht == true aur return lagana zaroori hai
        if (lft == false && rht == true) return lowestCommonAncestor(root.right, p, q);

        return null;
    }
    public boolean helper(TreeNode root, TreeNode p){
        if (root == null) return false;
        if( root.val== p.val) return true;

        boolean lft= helper( root.left, p);
        boolean rht= helper( root.right,p);

        return lft||rht;

    }
}