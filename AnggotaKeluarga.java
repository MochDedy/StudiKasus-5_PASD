public class AnggotaKeluarga {
    String nama;
    String generasi;

    AnggotaKeluarga(String nama, String generasi) {
        this.nama = nama;
        this.generasi = generasi;
    }

    void tampilAnggota() {
        System.out.println("Nama: " + nama + " | Generasi: " + generasi);
    }
}
