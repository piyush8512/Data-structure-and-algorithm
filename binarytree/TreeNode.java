// package binarytree;

// public class inordertraversal {
    
// }


  public class TreeNode {
   int data;
      TreeNode left;
      TreeNode right;
      TreeNode(int val) { data = val; left = null; right = null; };
  }
 

class Solution {
    public TreeNode searchBST(TreeNode root, int val) {
        if (root == null)  return null;
        if (root.data == val) return root;
        if (val < root.data) return searchBST(root.left, val);
        return searchBST(root.right, val);
    }
}
// tc: o(h) where h is the height of the tree, sc: o(h) due to recursive stack space