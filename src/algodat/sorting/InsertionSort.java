package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/**
 * Insertion Sort for {@link LinkedList} building a sorted chain in place via
 * node relinking and updating {@code head}/{@code tail} via setters.
 */
public final class InsertionSort {
    private InsertionSort() {
    }

    public static void sort(LinkedList list) {
        if (list == null || list.getLength() <= 1) {
            return;
        }
        boolean circular = SortSupport.prepare(list);
        Node sorted = null;
        Node curr = list.getHead();

        while (curr != null) {
            Node next = curr.getNext();
            if (sorted == null || SortSupport.compare(curr.getData(), sorted.getData()) <= 0) {
                curr.setNext(sorted);
                sorted = curr;
            } else {
                Node search = sorted;
                while (search.getNext() != null
                        && SortSupport.compare(search.getNext().getData(), curr.getData()) < 0) {
                    search = search.getNext();
                }
                curr.setNext(search.getNext());
                search.setNext(curr);
            }
            curr = next;
        }

        SortSupport.finalizeList(list, sorted, circular);
    }
}
