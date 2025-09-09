package BinaryTreeTraversals;

import java.util.LinkedList;
import java.util.Queue;

public class LevelOrderTraversal {
    // This traversal is breadth first traversal in which 
    // we go to each level and then print from left to right for all the levels
    // using a queue

    public static void levelOrder(Node root) {
        if(root == null) return;

        Queue <Node> queue = new LinkedList<>();
        queue.add(root);

        while(!queue.isEmpty()){
            Node node = queue.poll();

            System.out.println(node.data + " ");

            if(node.left != null ) queue.add(node.left);
            if(node.right != null) queue.add(node.right);
        }
    }
}
