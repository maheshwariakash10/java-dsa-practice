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
    public List<Integer> largestValues(TreeNode root) {
      Queue<TreeNode> q= new LinkedList<>();
      ArrayList<Integer> ans= new ArrayList<>();
      if (root == null) {
            return ans;
        }

      q.offer(root);

      while(!q.isEmpty()) {
        int size= q.size();
        int max= Integer.MIN_VALUE;

        for(int i=1; i<=size; i++){
            TreeNode x=  q.poll();
            if(max<x.val){
                max= x.val;
            }
            if(x.left!=null )q.offer(x.left);
            if(x.right!=null )q.offer(x.right);  
        }
        ans.add(max);
      }
      return ans;
    }
}