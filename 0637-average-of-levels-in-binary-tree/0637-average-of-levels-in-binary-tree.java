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
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> li= new ArrayList<>();

        Queue<TreeNode> q= new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()){
            double sum=0; 
            int size=q.size();
            for(int i=0; i< size; i++){
                TreeNode x= q.poll();
                sum+= x.val;
                if( x.left!= null) q.offer(x.left);
                if( x.right!= null) q.offer(x.right);
            }
            li.add(sum/size);
            
        }
        return li;
    }
}