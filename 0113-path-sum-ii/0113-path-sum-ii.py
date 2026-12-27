# Definition for a binary tree node.
# class TreeNode(object):
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution(object):
    
    def pathSum(self, root, targetSum):
        """
        :type root: Optional[TreeNode]
        :type targetSum: int
        :rtype: List[List[int]]
        """
        def dfs (node, target, path):
            if not node:
                return 
            path.append(node.val)
            if not node.left and not node.right:
                if node.val == target:
                    result.append(path[:])
            dfs(node.left, target-node.val,path)
            dfs(node.right, target-node.val,path)
            path.pop()
        result = []
        dfs(root, targetSum, [])
        return result