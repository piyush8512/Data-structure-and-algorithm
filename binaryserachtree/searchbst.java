// package binaryserachtree;

// public class searchbst {
    
// }

// Java program to implement Search in a Binary Search Tree
import java.util.*;

/*
   Definition for a binary tree node
*/
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution {
    public TreeNode searchBST(TreeNode root, int val) {
        if (root == null)  return null;
        if (root.val == val) return root;
        if (val < root.val) return searchBST(root.left, val);
        return searchBST(root.right, val);
    }
}

// Driver code starts here
class searchbst {
    public static void main(String[] args) {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);
        
        Solution obj = new Solution();
        int target = 2;
        TreeNode result = obj.searchBST(root, target);
        if (result != null) {
            System.out.println(result.val);
        } else {
            System.out.println("Not found");
        }
    }
}
//tc: o(h) where h is the height of the tree, sc: o(h) due to recursive stack space
