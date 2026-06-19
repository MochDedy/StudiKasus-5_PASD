package mak;

class Node {
    String nama;
    Node left, right;

    public Node(String nama) {
        this.nama = nama;
        left = null;
        right = null;
    }
}