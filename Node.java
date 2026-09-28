public class Node {
    String judul;
    Node nextNode;

    Node(String judulInput) {
        judul = judulInput;
        nextNode = null;
    }

    void checkData() {
        System.out.println(judul);
    }
}