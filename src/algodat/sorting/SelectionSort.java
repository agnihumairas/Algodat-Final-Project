package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/**
 * Selection Sort for {@link LinkedList} that extracts the minimum node from the
 * unsorted remainder and updates {@code head}/{@code tail} via setters.
 */
public final class SelectionSort {
    private SelectionSort() {
    }

    public static void sort(LinkedList list) {
        if (list == null || list.getLength() <= 1) {
            return;
        }
        boolean circular = SortSupport.prepare(list);
        Node remaining = list.getHead();
        Node sortedHead = null;
        Node sortedTail = null;

        while (remaining != null) {
            Node minNode = remaining;
            Node minPrev = null;
            Node prev = remaining;
            Node curr = remaining.getNext();

            while (curr != null) {
                if (SortSupport.compare(curr.getData(), minNode.getData()) < 0) {
                    minNode = curr;
                    minPrev = prev;
                }
                prev = curr;
                curr = curr.getNext();
            }

            if (minPrev == null) {
                remaining = remaining.getNext();
            } else {
                minPrev.setNext(minNode.getNext());
            }
            minNode.setNext(null);

            if (sortedHead == null) {
                sortedHead = minNode;
                sortedTail = minNode;
            } else {
                sortedTail.setNext(minNode);
                sortedTail = minNode;
            }
        }

        SortSupport.finalizeList(list, sortedHead, circular);
    }
}
