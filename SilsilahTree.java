public class SilsilahTree {
    Node root;

    SilsilahTree() {
        root = null;
    }

    void tambahNode(String nama) {
        Node baru = new Node(nama);
        if (root == null) {
            root = baru;
            System.out.println("[+] " + nama + " ditambahkan sebagai root.");
            return;
        }
    }
}
