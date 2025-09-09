package BinaryTreeTraversals;

public class PostorderTraversal {
    // traverse to the left subtree then right subtree then the root

    public static void postorder(Node root){
        if(root == null) return;

        postorder(root.left);
        postorder(root.right);
        System.out.println(root.data + " ");
    }
}
