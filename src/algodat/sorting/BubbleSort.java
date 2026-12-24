package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/**
 * Bubble Sort for {@link LinkedList} using node relinking and cross-package
 * {@code setHead}/{@code setTail} updates.
 */
public final class BubbleSort {
    private BubbleSort() {
    }

    public static void sort(LinkedList list) {
        if (list == null || list.getLength() <= 1) {
            return;
        }
        boolean circular = SortSupport.prepare(list);
        Node head = list.getHead();
        boolean swapped;
        Node sortedBoundary = null;

        do {
            swapped = false;
            Node prev = null;
            Node curr = head;

            while (curr != null && curr.getNext() != sortedBoundary) {
                Node next = curr.getNext();
                if (SortSupport.compare(curr.getData(), next.getData()) > 0) {
                    curr.setNext(next.getNext());
                    next.setNext(curr);
                    if (prev == null) {
                        head = next;
                    } else {
                        prev.setNext(next);
                    }
                    prev = next;
                    swapped = true;
                } else {
                    prev = curr;
                    curr = next;
                }
            }
            sortedBoundary = curr;
        } while (swapped);

        SortSupport.finalizeList(list, head, circular);
    }
}
