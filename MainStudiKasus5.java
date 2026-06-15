public class MainStudiKasus5 {
    public static void main(String[] args) {

        SilsilahTree tree = new SilsilahTree();

        System.out.println("--- Menambahkan Anggota Keluarga ---");
        tree.tambahNode("Kakek");
        tree.tambahNode("Ayah");
        tree.tambahNode("Paman");
        tree.tambahNode("Anak1");
        tree.tambahNode("Anak2");
        tree.tambahNode("Sepupu");
    }
}
