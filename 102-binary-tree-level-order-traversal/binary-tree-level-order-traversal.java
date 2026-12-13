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
        
        Deque<TreeNode>  deque = new ArrayDeque<TreeNode>();

        List<List<Integer>>  ans = new  ArrayList<List<Integer>>();


       if (root == null) return ans;
       deque.add(root);
        int level =0 ;

        while( deque.size() >0 ){

            int  size =  deque.size();

            ans.add( new ArrayList<Integer>()) ;

            for (int i =0 ;i <size; i++){

                TreeNode node= deque.pop();
                List<Integer> lst = ans.get(level);
                lst.add(node.val);


                if ( node.left != null)
                    deque.add(node.left);
                if (node.right != null)
                    deque.add(node.right);
            }

            level ++;
        }
        return ans ;
    }
}