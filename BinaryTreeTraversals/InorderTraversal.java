package BinaryTreeTraversals;

public class InorderTraversal {
    // in this traversal we traverse to the left subtree 
    // print left subtree, then root then right subtree
    // order = left -> root -> right

    public static void inorder(Node root) {
        if(root == null) {
            return;
        }

        inorder(root.left);
        System.out.println(root.data + " ");
        inorder(root.right);
    }
}
