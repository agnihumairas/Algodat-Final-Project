package algodat.demo;

import algodat.tree.BinarySearchTree;
import algodat.tree.BinaryTree;
import algodat.tree.HeapTree;
import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates {@link BinaryTree}, {@link BinarySearchTree}, and {@link HeapTree}.
 */
public final class TreeDemo {
    private TreeDemo() {
    }

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  TREE STRUCTURES DEMO");
        System.out.println("========================================");

        // 1. BinaryTree
        System.out.println("\n[1] BinaryTree (level-order insert 1..7):");
        BinaryTree bt = new BinaryTree();
        for (int v = 1; v <= 7; v++) {
            bt.insert(v);
        }
        System.out.println("Size=" + bt.size() + ", Height=" + bt.height());
        bt.printPreorder();
        bt.printInorder();
        bt.printPostorder();
        bt.printLevelOrder();

        // 2. BinarySearchTree
        System.out.println("\n[2] BinarySearchTree (insert, search, min/max, 3-case delete):");
        BinarySearchTree bst = new BinarySearchTree();
        for (int v : new int[]{50, 30, 70, 20, 40, 60, 80, 35}) {
            bst.insert(v);
        }
        bst.printInorder();
        bst.printPreorder();
        bst.printPostorder();
        bst.printLevelOrder();
        System.out.println("search(40)=" + bst.search(40) + ", search(99)=" + bst.search(99));
        System.out.println("min=" + bst.findMin() + ", max=" + bst.findMax());

        // Leaf deletion
        require(bst.delete(20), "Leaf delete failed");
        System.out.println("After delete(20) [leaf]      : " + bst.inorder());
        require(isSorted(bst.inorder()), "BST inorder broken after leaf delete");

        // 1-child deletion (40 only has left child 35)
        require(bst.delete(40), "1-child delete failed");
        System.out.println("After delete(40) [1-child]   : " + bst.inorder());
        require(isSorted(bst.inorder()), "BST inorder broken after 1-child delete");

        // 2-children deletion (root 50 has both subtrees)
        require(bst.delete(50), "2-children delete failed");
        System.out.println("After delete(50) [2-children]: " + bst.inorder());
        require(isSorted(bst.inorder()) && bst.size() == 5, "BST inorder/size broken after 2-children delete");

        // 3. HeapTree (Min-Heap & Max-Heap)
        System.out.println("\n[3] HeapTree (Min-Heap O(n) buildHeap & Max-Heap dynamic resize):");
        HeapTree minHeap = new HeapTree(true, 4);
        minHeap.buildHeap(new int[]{40, 10, 30, 50, 20, 5, 15});
        System.out.println("MinHeap built: " + minHeap);
        minHeap.printPreorder();
        minHeap.printInorder();
        minHeap.printPostorder();
        minHeap.printLevelOrder();
        List<Integer> extractedMin = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            extractedMin.add(minHeap.extractRoot());
        }
        System.out.println("MinHeap extract order: " + extractedMin);
        require(isSorted(extractedMin), "MinHeap extraction not sorted ascending");

        HeapTree maxHeap = new HeapTree(false, 2);
        for (int v : new int[]{12, 45, 7, 89, 23, 61}) {
            maxHeap.insert(v);
        }
        System.out.println("MaxHeap peek=" + maxHeap.peek() + ", state=" + maxHeap);
        require(maxHeap.peek() == 89, "MaxHeap peek mismatch");
    }

    private static boolean isSorted(List<Integer> list) {
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i - 1) > list.get(i)) {
                return false;
            }
        }
        return true;
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
