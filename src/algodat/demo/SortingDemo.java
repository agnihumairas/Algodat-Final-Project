package algodat.demo;

import algodat.linkedlist.CircularSinglyLinkedList;
import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;
import algodat.linkedlist.SinglyLinkedList;
import algodat.sorting.BubbleSort;
import algodat.sorting.InsertionSort;
import algodat.sorting.MergeSort;
import algodat.sorting.QuickSort;
import algodat.sorting.SelectionSort;
import java.util.List;
import java.util.function.Consumer;

/**
 * Demonstrates and verifies all five linked-list sorting algorithms.
 */
public final class SortingDemo {
    private SortingDemo() {
    }

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  LINKED LIST SORTING ALGORITHMS DEMO");
        System.out.println("========================================");

        Object[][] testCases = {
                {64, 34, 25, 12, 22, 11, 90},
                {5, 1, 5, 3, 2, 5, 1, 4},
                {1, 2, 3, 4, 5},
                {9, 7, 5, 3, 1},
                {42},
                {}
        };

        List<String> names = List.of("BubbleSort", "SelectionSort", "InsertionSort", "MergeSort", "QuickSort");
        List<Consumer<LinkedList>> sorters = List.of(
                BubbleSort::sort,
                SelectionSort::sort,
                InsertionSort::sort,
                MergeSort::sort,
                QuickSort::sort
        );

        System.out.println("\n[1] Sorting integer SinglyLinkedList across 6 cases:");
        for (int s = 0; s < names.size(); s++) {
            for (Object[] data : testCases) {
                SinglyLinkedList list = buildSingly(data);
                sorters.get(s).accept(list);
                verifySortedInts(list, data.length, names.get(s));
            }
            SinglyLinkedList sample = buildSingly(testCases[0]);
            sorters.get(s).accept(sample);
            System.out.printf("  %-14s -> %s%n", names.get(s), sample);
        }

        System.out.println("\n[2] Sorting strings with MergeSort:");
        SinglyLinkedList words = buildSingly(new Object[]{"Zebra", "Apple", "Mango", "Banana", "Cherry"});
        System.out.print("  Before: ");
        words.printList();
        MergeSort.sort(words);
        System.out.print("  After : ");
        words.printList();

        System.out.println("\n[3] Sorting CircularSinglyLinkedList with QuickSort (preserving circular invariant):");
        CircularSinglyLinkedList circular = new CircularSinglyLinkedList();
        for (int v : new int[]{38, 27, 43, 3, 9, 82, 10}) {
            circular.append(v);
        }
        System.out.print("  Before: ");
        circular.printList();
        QuickSort.sort(circular);
        System.out.print("  After : ");
        circular.printList();
        if (!circular.verifyInvariant()) {
            throw new AssertionError("Circular invariant broken after QuickSort");
        }
        System.out.println("  Circular invariant valid: " + circular.verifyInvariant());
    }

    private static SinglyLinkedList buildSingly(Object[] items) {
        SinglyLinkedList list = new SinglyLinkedList();
        for (Object item : items) {
            list.append(item);
        }
        return list;
    }

    private static void verifySortedInts(LinkedList list, int expectedLength, String sorterName) {
        if (list.getLength() != expectedLength) {
            throw new AssertionError(sorterName + ": length mismatch");
        }
        Node curr = list.getHead();
        Integer prev = null;
        Node last = null;
        while (curr != null) {
            int val = (Integer) curr.getData();
            if (prev != null && prev > val) {
                throw new AssertionError(sorterName + ": list not sorted at " + prev + " > " + val);
            }
            prev = val;
            last = curr;
            curr = curr.getNext();
        }
        if (list.getTail() != last) {
            throw new AssertionError(sorterName + ": tail pointer inconsistent");
        }
    }
}
