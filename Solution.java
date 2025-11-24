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
    public void inorder(TreeNode root, ArrayList<TreeNode> list){
        if(root == null){
            return;
        }

        inorder(root.left, list);
        list.add(root);
        inorder(root.right, list);
    }

    public TreeNode increasingBST(TreeNode root){
        if(root == null) return null;
        ArrayList<TreeNode> list = new ArrayList<TreeNode>();
        inorder(root, list);
        root = list.get(0);
        TreeNode current = root;
        for(int i = 1; i < list.size(); i++){
            current.left = null;
            current.right = list.get(i);
            current = current.right;
        }
        current.left = current.right = null;

        return(root);
    }
}
