public class PengunjungCafe24 {

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor meja: " + nomorMeja);
        System.out.println("Daftar pengunjung:");

        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }

        System.out.println();
    }

    static int hitungTotalBelanja(int... harga) {
        int total = 0;

        for (int nilai : harga) {
            total += nilai;
        }

        return total;
    }

    public static void main(String[] args) {

        daftarPengunjung(1, "Ali", "Budi", "Citra");

        System.out.println("Total belanja 1 barang: Rp"
                + hitungTotalBelanja(5000));

        System.out.println("Total belanja 3 barang: Rp"
                + hitungTotalBelanja(5000, 8000, 12000));

        System.out.println("Total belanja 5 barang: Rp"
                + hitungTotalBelanja(1000, 2000, 3000, 4000, 5000));
    }
}
