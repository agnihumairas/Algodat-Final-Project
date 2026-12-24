package algodat.demo;

import algodat.linkedlist.CircularDoublyLinkedList;
import algodat.linkedlist.CircularSinglyLinkedList;
import algodat.linkedlist.DoublyLinkedList;
import algodat.linkedlist.SinglyLinkedList;
import algodat.oop.Aktor;
import algodat.oop.Film;

/**
 * Demonstrates {@code algodat.oop} domain entities and all four linked list variants.
 */
public final class LinkedListDemo {
    private LinkedListDemo() {
    }

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  LINKED LIST & OOP ENTITAS DEMO");
        System.out.println("========================================");

        // 1. Preserved original OOP domain scenario
        System.out.println("\n[1] SinglyLinkedList with Entitas / Film / Aktor (original demo):");
        SinglyLinkedList daftarFilm = new SinglyLinkedList();
        Film interstellar = new Film("Interstellar");
        Film inception = new Film("Inception");
        Aktor anne = new Aktor("Anne Hathaway");
        daftarFilm.append(interstellar);
        daftarFilm.append(inception);
        daftarFilm.append(anne);
        interstellar.tonton();
        anne.beraksi();

        System.out.print("Isi Daftar: ");
        daftarFilm.printList();

        Object hasil = daftarFilm.find(new Film("Inception"));
        System.out.println("Cari Film(\"Inception\"): " + (hasil != null ? "Ditemukan -> " + hasil : "Tidak ditemukan"));
        require(hasil != null, "Expected to find Inception");

        boolean removedAnne = daftarFilm.removeByValue(new Aktor("Anne Hathaway"));
        System.out.println("Hapus Anne Hathaway: " + removedAnne);
        System.out.print("Sisa daftar: ");
        daftarFilm.printList();
        require(removedAnne && daftarFilm.getLength() == 2, "Expected Anne Hathaway removed and length 2");

        // 2. SinglyLinkedList full CRUD
        System.out.println("\n[2] SinglyLinkedList CRUD & reverse:");
        SinglyLinkedList sll = new SinglyLinkedList(20);
        sll.prepend(10);
        sll.append(40);
        sll.insert(2, 30);
        sll.printList();
        sll.set(1, 15);
        System.out.println("get(1)=" + sll.get(1) + ", indexOf(30)=" + sll.indexOf(30));
        sll.remove(2);
        sll.reverse();
        System.out.print("After remove(2) & reverse: ");
        sll.printList();
        require(sll.getHead().getData().equals(40) && sll.getTail().getData().equals(10), "SLL reverse mismatch");

        // 3. CircularSinglyLinkedList
        System.out.println("\n[3] CircularSinglyLinkedList (do-while & tail.next == head):");
        CircularSinglyLinkedList csll = new CircularSinglyLinkedList("A");
        csll.append("B");
        csll.append("C");
        csll.prepend("Start");
        csll.insert(2, "Mid");
        csll.printList();
        require(csll.verifyInvariant(), "CSLL invariant failed after inserts");
        csll.removeFirst();
        csll.removeLast();
        csll.reverse();
        System.out.print("After removeFirst, removeLast, reverse: ");
        csll.printList();
        require(csll.verifyInvariant(), "CSLL invariant failed after mutations");
        System.out.println("CSLL invariant valid: " + csll.verifyInvariant());

        // 4. DoublyLinkedList
        System.out.println("\n[4] DoublyLinkedList (O(1) ends, O(n/2) bidirectional access):");
        DoublyLinkedList dll = new DoublyLinkedList(10);
        dll.append(20);
        dll.append(30);
        dll.append(40);
        dll.prepend(5);
        dll.insert(3, 25);
        System.out.print("Forward : ");
        dll.printList();
        System.out.print("Reverse : ");
        dll.printReverse();
        System.out.println("get(4)=" + dll.get(4) + ", set(4, 35)=" + dll.set(4, 35));
        dll.remove(2);
        dll.removeFirst();
        dll.removeLast();
        dll.printList();
        require(dll.getLength() == 3, "DLL length mismatch");

        // 5. CircularDoublyLinkedList
        System.out.println("\n[5] CircularDoublyLinkedList (tail.next == head && head.prev == tail):");
        CircularDoublyLinkedList cdll = new CircularDoublyLinkedList("X");
        cdll.append("Y");
        cdll.append("Z");
        cdll.prepend("W");
        System.out.print("Forward : ");
        cdll.printList();
        System.out.print("Reverse : ");
        cdll.printReverse();
        require(cdll.verifyInvariant(), "CDLL invariant failed");
        cdll.remove(1);
        cdll.reverse();
        System.out.print("After remove(1) & reverse: ");
        cdll.printList();
        require(cdll.verifyInvariant(), "CDLL invariant failed after reverse");
        System.out.println("CDLL invariant valid: " + cdll.verifyInvariant());
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
