package BinaryTreeTraversals;

public class PreorderTraversal {
    // order = root -> left -> right

    public static void preorder(Node root) {
        if(root == null) {
            return;
        }

        System.out.println(root + " ");
        preorder(root.left);
        preorder(root.right);
    }
}
