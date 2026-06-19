package mak;

    public class SilsilahKeluarga {

    static Node root;

    // Cari node
    public static Node cari(Node node, String nama) {
        if (node == null)
            return null;

        if (node.nama.equalsIgnoreCase(nama))
            return node;

        Node hasil = cari(node.left, nama);

        if (hasil == null)
            hasil = cari(node.right, nama);

        return hasil;
    }

    // Tambah node
    public static void tambahNode(String parent,
                                  String namaBaru,
                                  boolean kiri) {

        Node parentNode = cari(root, parent);

        if (parentNode == null) {
            System.out.println("Parent tidak ditemukan!");
            return;
        }

        if (kiri) {
            if (parentNode.left == null)
                parentNode.left = new Node(namaBaru);
            else
                System.out.println("Child kiri sudah terisi!");
        } else {
            if (parentNode.right == null)
                parentNode.right = new Node(namaBaru);
            else
                System.out.println("Child kanan sudah terisi!");
        }
    }

    // Hapus node
    public static void hapusNode(String nama) {

        if (root == null)
            return;

        if (root.nama.equalsIgnoreCase(nama)) {
            root = null;
            return;
        }

        hapus(root, nama);
    }

    private static void hapus(Node parent, String nama) {

        if (parent.left != null &&
            parent.left.nama.equalsIgnoreCase(nama)) {
            parent.left = null;
            return;
        }

        if (parent.right != null &&
            parent.right.nama.equalsIgnoreCase(nama)) {
            parent.right = null;
            return;
        }

        if (parent.left != null)
            hapus(parent.left, nama);

        if (parent.right != null)
            hapus(parent.right, nama);
    }

    // PREORDER
    public static void preorder(Node node) {
        if (node != null) {
            System.out.print(node.nama + " -> ");
            preorder(node.left);
            preorder(node.right);
        }
    }

    // INORDER
    public static void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.nama + " -> ");
            inorder(node.right);
        }
    }

    // POSTORDER
    public static void postorder(Node node) {
        if (node != null) {
            postorder(node.left);
            postorder(node.right);
            System.out.print(node.nama + " -> ");
        }
    }

    // Cari parent
    public static String cariParent(String nama) {
        return cariParent(root, null, nama);
    }

    private static String cariParent(Node node,
                                     Node parent,
                                     String nama) {

        if (node == null)
            return null;

        if (node.nama.equalsIgnoreCase(nama)) {
            if (parent == null)
                return "Root (Tidak memiliki parent)";
            return parent.nama;
        }

        String kiri = cariParent(node.left, node, nama);

        if (kiri != null)
            return kiri;

        return cariParent(node.right, node, nama);
    }

    // Tampilkan child
    public static void tampilChild(String nama) {

        Node node = cari(root, nama);

        if (node == null) {
            System.out.println("Node tidak ditemukan!");
            return;
        }

        System.out.println("Child dari " + nama + ":");

        if (node.left != null)
            System.out.println("Left  : " + node.left.nama);
        else
            System.out.println("Left  : Tidak ada");

        if (node.right != null)
            System.out.println("Right : " + node.right.nama);
        else
            System.out.println("Right : Tidak ada");
    }

    public static void main(String[] args) {

        // Membuat silsilah keluarga
        root = new Node("Kakek");

        root.left = new Node("Ayah");
        root.right = new Node("Paman");

        root.left.left = new Node("Anak1");
        root.left.right = new Node("Anak2");

        root.right.right = new Node("Sepupu");

        System.out.println("=== PREORDER ===");
        preorder(root);

        System.out.println("\n\n=== INORDER ===");
        inorder(root);

        System.out.println("\n\n=== POSTORDER ===");
        postorder(root);

        System.out.println("\n");

        System.out.println("Parent Anak1 : "
                + cariParent("Anak1"));

        tampilChild("Ayah");

        System.out.println("\n=== TAMBAH NODE ===");
        tambahNode("Anak1", "Cucu", true);

        preorder(root);

        System.out.println("\n\n=== HAPUS NODE SEPUPU ===");
        hapusNode("Sepupu");

        preorder(root);
    }
}