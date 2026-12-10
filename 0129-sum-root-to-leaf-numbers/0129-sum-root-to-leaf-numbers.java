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
    
    public int sumNumbers(TreeNode root) {
        if (root == null) return 0;
        int ans= helper(root, 0);
        return ans;        
    }

    public int  helper(TreeNode root, int sum  ) {
        if( root==null) return 0;
        if(root.left== null && root.right== null){
            return  sum*10 + root.val;
        }
        sum= sum*10 + root.val;
         
      

        int leftPath= helper ( root.left , sum);
        int rightPath=  helper ( root.right , sum);

        return leftPath+rightPath;
        

    } 


}