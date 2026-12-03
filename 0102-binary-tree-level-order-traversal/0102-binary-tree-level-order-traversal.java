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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> fl= new ArrayList<>();
        if(root==null) return fl;
        Queue<TreeNode> Q= new LinkedList<>();
        Q.offer(root);

        while(!Q.isEmpty()){
            List<Integer> li= new ArrayList<>(); 
            int size= Q.size();

            while(size>0){
                TreeNode front = Q.poll();
                 li.add(front.val);
                 if(front.left!=null) Q.offer(front.left);
                 if(front.right!=null) Q.offer(front.right);
                 size--;
                 
            }
            fl.add(li);

        }
        return fl;
    }

}