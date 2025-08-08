/*7.Given a binary tree and two nodes p and q, find their Lowest Common Ancestor (LCA).

        3
      / \
      5   1
     / \ / \
    6  2 0  8
      / \
     7   4
p = 5, q = 1

output : 3
 */

// Definition for a binary tree node.
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int x) { val = x; }
}

public class LCA {
    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) {
            return root;
        }

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if (left != null && right != null) {
            return root;
        }

        return left != null ? left : right;
    }

    public static void main(String[] args) {
        // Example usage:
        TreeNode root = new TreeNode(3);
        TreeNode p = new TreeNode(5);
        TreeNode q = new TreeNode(1);
        root.left = p;
        root.right = q;
        p.left = new TreeNode(6);
        p.right = new TreeNode(2);
        q.left = new TreeNode(0);
        q.right = new TreeNode(8);
        p.right.left = new TreeNode(7);
        p.right.right = new TreeNode(4);

        TreeNode lca = lowestCommonAncestor(root, p, q);
        System.out.println("LCA of " + p.val + " and " + q.val + " is: " + lca.val); // Output: 3
    }
}
