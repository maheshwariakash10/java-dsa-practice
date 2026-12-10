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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> fl= new ArrayList<>();
        if(root== null) return fl;

        Queue<TreeNode> q= new LinkedList<>();
        boolean check= true;
        q.offer(root);

        while(!q.isEmpty()){
            
            int size= q.size();
            List<Integer> li= new ArrayList<>();
            for(int i=0; i< size; i++){
                TreeNode front= q.poll();
                li.add(front.val);
                    if(front.left!=null) q.offer(front.left);
                    if(front.right!=null) q.offer(front.right);            
            }
            if(check==true){
                fl.add(li);
                check=false;
            }
            else{
                Collections.reverse(li);
                fl.add(li);
                check=true;
            }
        }
        return fl;
    }
}