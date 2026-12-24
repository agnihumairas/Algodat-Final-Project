package algodat.tree;

import algodat.queue.LinkedQueue;
import java.util.ArrayList;
import java.util.List;

/**
 * Binary Search Tree maintaining the invariant {@code left < node < right}.
 * Supports insert, search, findMin, findMax, delete (leaf, 1-child, 2-children
 * via inorder successor), and all four classic tree traversals.
 */
public class BinarySearchTree {
    private TreeNode root;
    private int count;

    public BinarySearchTree() {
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
     * Inserts {@code value} if not already present. Returns {@code true} if inserted.
     */
    public boolean insert(int value) {
        if (root == null) {
            root = new TreeNode(value);
            count = 1;
            return true;
        }
        TreeNode curr = root;
        while (true) {
            if (value == curr.getData()) {
                return false;
            }
            if (value < curr.getData()) {
                if (curr.getLeft() == null) {
                    curr.setLeft(new TreeNode(value));
                    count++;
                    return true;
                }
                curr = curr.getLeft();
            } else {
                if (curr.getRight() == null) {
                    curr.setRight(new TreeNode(value));
                    count++;
                    return true;
                }
                curr = curr.getRight();
            }
        }
    }

    public boolean search(int value) {
        return findNode(value) != null;
    }

    public TreeNode findNode(int value) {
        TreeNode curr = root;
        while (curr != null) {
            if (value == curr.getData()) {
                return curr;
            }
            curr = value < curr.getData() ? curr.getLeft() : curr.getRight();
        }
        return null;
    }

    public Integer findMin() {
        if (root == null) {
            return null;
        }
        return minNode(root).getData();
    }

    public Integer findMax() {
        if (root == null) {
            return null;
        }
        TreeNode curr = root;
        while (curr.getRight() != null) {
            curr = curr.getRight();
        }
        return curr.getData();
    }

    private TreeNode minNode(TreeNode node) {
        TreeNode curr = node;
        while (curr.getLeft() != null) {
            curr = curr.getLeft();
        }
        return curr;
    }

    /**
     * Deletes {@code value} handling leaf, single-child, and two-child cases.
     * Returns {@code true} if a node was removed.
     */
    public boolean delete(int value) {
        int before = count;
        root = deleteHelper(root, value);
        return count < before;
    }

    private TreeNode deleteHelper(TreeNode node, int value) {
        if (node == null) {
            return null;
        }
        if (value < node.getData()) {
            node.setLeft(deleteHelper(node.getLeft(), value));
        } else if (value > node.getData()) {
            node.setRight(deleteHelper(node.getRight(), value));
        } else {
            // Case 1: leaf
            if (node.getLeft() == null && node.getRight() == null) {
                count--;
                return null;
            }
            // Case 2: one child
            if (node.getLeft() == null) {
                count--;
                return node.getRight();
            }
            if (node.getRight() == null) {
                count--;
                return node.getLeft();
            }
            // Case 3: two children -> replace with inorder successor
            TreeNode successor = minNode(node.getRight());
            node.setData(successor.getData());
            node.setRight(deleteHelper(node.getRight(), successor.getData()));
        }
        return node;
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
