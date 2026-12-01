import java.util.Scanner;

public class Kafe24 {

    public static void Menu() {
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15.000");
        System.out.println("2. Cappuccino - Rp 20.000");
        System.out.println("3. Latte - Rp 22.000");
        System.out.println("4. Teh Tarik - Rp 12.000");
        System.out.println("5. Roti Bakar - Rp 10.000");
        System.out.println("6. Mie Goreng - Rp 18.000");
        System.out.println("==========================");
    }

    public static int hitungTotalHargaNoAbsen24(int pilihanMenu, int banyakItem) {

        int[] hargaItems = {
            15000, 20000, 22000, 12000, 10000, 18000
        };

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;

        return hargaTotal;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {

        double persenDiskon = 0;

        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            persenDiskon = 0.50;
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            persenDiskon = 0.30;
        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            persenDiskon += 0.10;
        }

        if (persenDiskon > 1.0) {
            persenDiskon = 1.0;
        }

        int nominalDiskon = (int) (total * persenDiskon);

        return nominalDiskon;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int total = 0;

        Menu();

        System.out.println("Silakan pesan 2 jenis menu.");
        System.out.println();

        for (int i = 0; i < 2; i++) {

            System.out.print("Masukkan nomor menu (1-6): ");
            int menu = sc.nextInt();

            if (menu < 1 || menu > 6) {
                System.out.println("Menu tidak tersedia");
                i--;
                continue;
            }

            System.out.print("Masukkan jumlah item: ");
            int jumlah = sc.nextInt();

            if (jumlah <= 0) {
                System.out.println("Jumlah item tidak valid");
                i--;
                continue;
            }

            int hargaPesanan = hitungTotalHargaNoAbsen24(menu, jumlah);

            total += hargaPesanan;

            System.out.println("Harga pesanan: Rp" + hargaPesanan);
            System.out.println();
        }

        sc.nextLine();

        System.out.print("Apakah Anda member? (y/n): ");
        boolean member = sc.nextLine().equalsIgnoreCase("y");

        System.out.print("Masukkan kode promo: ");
        String kodePromo = sc.nextLine();

        int diskon = hitungDiskon(total, kodePromo, member);

        int totalBayar = total - diskon;

        System.out.println();
        System.out.println("===== RINCIAN PEMBAYARAN =====");
        System.out.println("Total harga       : Rp" + total);
        System.out.println("Besar diskon      : Rp" + diskon);
        System.out.println("Total pembayaran  : Rp" + totalBayar);

        sc.close();
    }
}
