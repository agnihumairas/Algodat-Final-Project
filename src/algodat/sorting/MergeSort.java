package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/**
 * Top-down stable Merge Sort for {@link LinkedList}.
 * Splits using slow/fast pointers in O(n), merges in O(n), yielding O(n log n) time.
 */
public final class MergeSort {
    private MergeSort() {
    }

    public static void sort(LinkedList list) {
        if (list == null || list.getLength() <= 1) {
            return;
        }
        boolean circular = SortSupport.prepare(list);
        Node sortedHead = mergeSort(list.getHead());
        SortSupport.finalizeList(list, sortedHead, circular);
    }

    private static Node mergeSort(Node head) {
        if (head == null || head.getNext() == null) {
            return head;
        }
        Node mid = getMiddle(head);
        Node rightHead = mid.getNext();
        mid.setNext(null);

        Node left = mergeSort(head);
        Node right = mergeSort(rightHead);
        return merge(left, right);
    }

    private static Node getMiddle(Node head) {
        Node slow = head;
        Node fast = head.getNext();
        while (fast != null && fast.getNext() != null) {
            slow = slow.getNext();
            fast = fast.getNext().getNext();
        }
        return slow;
    }

    private static Node merge(Node a, Node b) {
        Node dummy = new Node(null);
        Node tail = dummy;
        while (a != null && b != null) {
            if (SortSupport.compare(a.getData(), b.getData()) <= 0) {
                tail.setNext(a);
                a = a.getNext();
            } else {
                tail.setNext(b);
                b = b.getNext();
            }
            tail = tail.getNext();
        }
        tail.setNext(a != null ? a : b);
        return dummy.getNext();
    }
}
