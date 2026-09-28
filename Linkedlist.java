public class Linkedlist {
    Node head = null;
    Node tail = null;

    void insertNode(Node newNode) {
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.nextNode = newNode;
            tail = newNode;
        }
    }

    Node searchNode(String judul) {
        Node current = head;
        while (current != null) {
            if (current.judul.equals(judul)) {
                return current;
            }
            current = current.nextNode;
        }
        return null;
    }

    void deleteNode(String judul) {
        if (head == null) {
            System.out.println("List kosong");
            return;
        }

        if (head.judul.equals(judul)) {
            head = head.nextNode;
            if (head == null) {
                tail = null;
            }
            return;
        }

        Node current = head;
        while (current.nextNode != null && !current.nextNode.judul.equals(judul)) {
            current = current.nextNode;
        }

        if (current.nextNode == null) {
            System.out.println("Film tidak ditemukan");
        } else {
            if (current.nextNode == tail) {
                tail = current;
            }
            current.nextNode = current.nextNode.nextNode;
        }
    }

    void checkList() {
        if (head == null) {
            System.out.println("List kosong");
            return;
        }
        Node current = head;
        while (current != null) {
            current.checkData();
            current = current.nextNode;
        }
    }
}