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
        List<List<Integer>> result = new ArrayList<>();
        
        if(root == null) { return result; }

        //using queue to traverse level wise
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root); //enetring root as first node

        while(!queue.isEmpty()){
            //checking the size of each level in order to maintain level wise output
            int size = queue.size();
            List<Integer> level = new ArrayList<>();

            //iterating only upto size of each level
            for(int i = 0; i < size; i++){

                //getting nodes in order
                TreeNode node = queue.poll();
                level.add(node.val);

                //checking for left and right children and adding them in the queue for processing
                if(node.left != null){
                    queue.offer(node.left);
                }

                if(node.right != null){
                    queue.offer(node.right);
                }
            }
            //aading each level in the final result
            result.add(level);
        }
        return result;
    }
}
