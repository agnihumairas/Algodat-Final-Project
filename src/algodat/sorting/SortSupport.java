package algodat.sorting;

import algodat.linkedlist.CircularSinglyLinkedList;
import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/**
 * Shared internal helpers for linked-list sorting algorithms.
 * Safely breaks/restores circular links and performs warning-free value comparisons.
 */
final class SortSupport {
    private SortSupport() {
    }

    static boolean isCircular(LinkedList list) {
        return list instanceof CircularSinglyLinkedList
                || (list.getHead() != null && list.getTail() != null
                && list.getTail().getNext() == list.getHead());
    }

    static boolean prepare(LinkedList list) {
        boolean circular = isCircular(list);
        if (circular && list.getTail() != null) {
            list.getTail().setNext(null);
        }
        return circular;
    }

    static void finalizeList(LinkedList list, Node newHead, boolean circular) {
        list.setHead(newHead);
        Node curr = newHead;
        Node newTail = null;
        int count = 0;
        while (curr != null) {
            newTail = curr;
            curr = curr.getNext();
            count++;
        }
        list.setTail(newTail);
        list.setLength(count);
        if (circular && newTail != null) {
            newTail.setNext(newHead);
        }
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    static int compare(Object a, Object b) {
        if (a == b) {
            return 0;
        }
        if (a == null) {
            return -1;
        }
        if (b == null) {
            return 1;
        }
        if (a instanceof Number na && b instanceof Number nb) {
            if (a instanceof Integer ia && b instanceof Integer ib) {
                return Integer.compare(ia, ib);
            }
            return Double.compare(na.doubleValue(), nb.doubleValue());
        }
        if (a.getClass() == b.getClass() && a instanceof Comparable ca) {
            return ca.compareTo(b);
        }
        return String.valueOf(a).compareTo(String.valueOf(b));
    }
}
