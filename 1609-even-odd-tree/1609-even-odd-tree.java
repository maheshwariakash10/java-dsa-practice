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
    public boolean isEvenOddTree(TreeNode root) {
        Queue<TreeNode> q= new LinkedList<>();

        q.offer(root);
        int level=0;
        
        while(!q.isEmpty()){
            int size= q.size();
            
            List<Integer> li= new ArrayList<>();

            for( int i=0 ; i< size; i++){
                TreeNode x= q.poll();
                if(level%2== 0 && x.val%2== 0) return false;
                if(level%2!= 0 && x.val%2!= 0) return false;
                li.add(x.val);
                if( i!=0){
                    if( level%2==0  && li.get(i-1) >= li.get(i)) return false;
                    if( level%2!= 0 && li.get(i-1) <= li.get(i)) return false;
                    
                }


                if( x.left!=null) q.offer(x.left);
                if( x.right!=null) q.offer(x.right);
            }
            level++;
        }

        return true;
    }
}