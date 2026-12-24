package algodat.tree;

import algodat.queue.LinkedQueue;
import java.util.ArrayList;
import java.util.List;

/**
 * General Binary Tree supporting level-order insertion and all four classic
 * traversals: preorder, inorder, postorder, and level-order (BFS).
 * Reuses {@link LinkedQueue} from {@code algodat.queue}.
 */
public class BinaryTree {
    private TreeNode root;
    private int count;

    public BinaryTree() {
        this.root = null;
        this.count = 0;
    }

    public TreeNode getRoot() {
        return root;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public int size() {
        return count;
    }

    public void clear() {
        root = null;
        count = 0;
    }

    /**
     * Inserts {@code value} at the first available level-order slot (complete tree fill).
     */
    public void insert(int value) {
        TreeNode newNode = new TreeNode(value);
        if (root == null) {
            root = newNode;
            count = 1;
            return;
        }
        LinkedQueue queue = new LinkedQueue();
        queue.enqueue(root);
        while (!queue.isEmpty()) {
            TreeNode curr = (TreeNode) queue.dequeue();
            if (curr.getLeft() == null) {
                curr.setLeft(newNode);
                count++;
                return;
            }
            queue.enqueue(curr.getLeft());
            if (curr.getRight() == null) {
                curr.setRight(newNode);
                count++;
                return;
            }
            queue.enqueue(curr.getRight());
        }
    }

    public int height() {
        return heightHelper(root);
    }

    private int heightHelper(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(heightHelper(node.getLeft()), heightHelper(node.getRight()));
    }

    public List<Integer> preorder() {
        List<Integer> result = new ArrayList<>();
        preorderHelper(root, result);
        return result;
    }

    private void preorderHelper(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        result.add(node.getData());
        preorderHelper(node.getLeft(), result);
        preorderHelper(node.getRight(), result);
    }

    public List<Integer> inorder() {
        List<Integer> result = new ArrayList<>();
        inorderHelper(root, result);
        return result;
    }

    private void inorderHelper(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        inorderHelper(node.getLeft(), result);
        result.add(node.getData());
        inorderHelper(node.getRight(), result);
    }

    public List<Integer> postorder() {
        List<Integer> result = new ArrayList<>();
        postorderHelper(root, result);
        return result;
    }

    private void postorderHelper(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        postorderHelper(node.getLeft(), result);
        postorderHelper(node.getRight(), result);
        result.add(node.getData());
    }

    public List<Integer> levelOrder() {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        LinkedQueue queue = new LinkedQueue();
        queue.enqueue(root);
        while (!queue.isEmpty()) {
            TreeNode curr = (TreeNode) queue.dequeue();
            result.add(curr.getData());
            if (curr.getLeft() != null) {
                queue.enqueue(curr.getLeft());
            }
            if (curr.getRight() != null) {
                queue.enqueue(curr.getRight());
            }
        }
        return result;
    }

    public void printPreorder() {
        System.out.println("Preorder   : " + preorder());
    }

    public void printInorder() {
        System.out.println("Inorder    : " + inorder());
    }

    public void printPostorder() {
        System.out.println("Postorder  : " + postorder());
    }

    public void printLevelOrder() {
        System.out.println("Level-Order: " + levelOrder());
    }
}
