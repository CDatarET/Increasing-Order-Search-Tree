/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     public int val;
 *     public TreeNode left;
 *     public TreeNode right;
 *     public TreeNode(int val=0, TreeNode left=null, TreeNode right=null) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
public class Solution {
    public void inorder(TreeNode root, List<TreeNode> list){
        if(root == null){
            return;
        }

        inorder(root.left, list);
        list.Add(root);
        inorder(root.right, list);
    }

    public TreeNode IncreasingBST(TreeNode root) {
        if(root == null) return null;
        List<TreeNode> list = new List<TreeNode>();
        inorder(root, list);
        root = list[0];
        TreeNode current = root;
        for(int i = 1; i < list.Count(); i++){
            current.left = null;
            current.right = list[i];
            current = current.right;
        }
        current.left = current.right = null;

        return(root);
    }
}
