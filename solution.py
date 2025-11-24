# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def inorder(self, root, arr):
        if not root : return

        self.inorder(root.left, arr)
        arr.append(root)
        self.inorder(root.right, arr)

    def increasingBST(self, root):
        if not root : return None

        arr = []
        self.inorder(root, arr)
        root = arr[0]
        current = root
        for node in arr[1:len(arr)]:
            current.left = None
            current.right = node
            current = current.right
        
        current.left = current.right = None

        return root
