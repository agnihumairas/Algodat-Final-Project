public class Main {
    public static void main(String[] args) {
        Linkedlist listFilm = new Linkedlist();

        listFilm.insertNode(new Node("Inception"));
        listFilm.insertNode(new Node("Interstellar"));
        listFilm.insertNode(new Node("Dark Knight"));

        System.out.println("Isi list:");
        listFilm.checkList();

        Node hasil = listFilm.searchNode("Interstellar");
        if (hasil != null) {
            System.out.println("Film Interstellar ditemukan");
        } else {
            System.out.println("Film Interstellar tidak ditemukan");
        }

        listFilm.deleteNode("Inception");
        System.out.println("Setelah hapus Inception:");
        listFilm.checkList();
    }
}