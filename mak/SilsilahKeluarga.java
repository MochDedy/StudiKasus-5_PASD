package mak;

    public class SilsilahKeluarga {

    // 2. Traversal Preorder (Root -> Left -> Right)
    public static void preorder(Node node) {
        if (node != null) {
            System.out.print(node.nama + " -> ");
            preorder(node.left);
            preorder(node.right);
        }
    }

    // 3. Traversal Inorder (Left -> Root -> Right)
    public static void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.nama + " -> ");
            inorder(node.right);
        }
    }

    // 4. Traversal Postorder (Left -> Right -> Root)
    public static void postorder(Node node) {
        if (node != null) {
            postorder(node.left);
            postorder(node.right);
            System.out.print(node.nama + " -> ");
        }
    }

    public static void main(String[] args) {
        // Menyusun struktur pohon sesuai gambar silsilah
        Node root = new Node("Kakek");
        root.left = new Node("Ayah");
        root.right = new Node("Paman");

        root.left.left = new Node("Anak1");
        root.left.right = new Node("Anak2");
        root.right.right = new Node("Sepupu");

        // Menampilkan Hasil Pembacaan Traversal
        System.out.println("--- HASIL TRAVERSAL DI JAVA ---");
        
        System.out.print("Preorder  : ");
        preorder(root);
        System.out.println("Selesai");

        System.out.print("Inorder   : ");
        inorder(root);
        System.out.println("Selesai");

        System.out.print("Postorder : ");
        postorder(root);
        System.out.println("Selesai");
    }
}