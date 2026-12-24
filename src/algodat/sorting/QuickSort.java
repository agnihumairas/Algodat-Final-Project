package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/**
 * 3-way Quick Sort for {@link LinkedList}.
 * Partitions nodes into less, equal, and greater chains around the head pivot,
 * cleanly handling duplicates and updating {@code head}/{@code tail} via setters.
 */
public final class QuickSort {
    private QuickSort() {
    }

    public static void sort(LinkedList list) {
        if (list == null || list.getLength() <= 1) {
            return;
        }
        boolean circular = SortSupport.prepare(list);
        Node sortedHead = quickSort(list.getHead())[0];
        SortSupport.finalizeList(list, sortedHead, circular);
    }

    private static Node[] quickSort(Node head) {
        if (head == null || head.getNext() == null) {
            return new Node[]{head, head};
        }
        Object pivot = head.getData();

        Node lessHead = null, lessTail = null;
        Node eqHead = null, eqTail = null;
        Node greaterHead = null, greaterTail = null;

        Node curr = head;
        while (curr != null) {
            Node next = curr.getNext();
            curr.setNext(null);
            int cmp = SortSupport.compare(curr.getData(), pivot);
            if (cmp < 0) {
                if (lessHead == null) {
                    lessHead = lessTail = curr;
                } else {
                    lessTail.setNext(curr);
                    lessTail = curr;
                }
            } else if (cmp == 0) {
                if (eqHead == null) {
                    eqHead = eqTail = curr;
                } else {
                    eqTail.setNext(curr);
                    eqTail = curr;
                }
            } else {
                if (greaterHead == null) {
                    greaterHead = greaterTail = curr;
                } else {
                    greaterTail.setNext(curr);
                    greaterTail = curr;
                }
            }
            curr = next;
        }

        Node[] left = quickSort(lessHead);
        Node[] right = quickSort(greaterHead);

        Node resultHead;
        Node resultTail;

        if (left[0] != null) {
            resultHead = left[0];
            left[1].setNext(eqHead);
        } else {
            resultHead = eqHead;
        }

        if (right[0] != null) {
            eqTail.setNext(right[0]);
            resultTail = right[1];
        } else {
            resultTail = eqTail;
        }

        return new Node[]{resultHead, resultTail};
    }
}
