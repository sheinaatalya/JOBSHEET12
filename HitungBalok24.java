import java.util.Scanner;

public class HitungBalok24 {

    public static int hitungLuas(int pjg, int lb) {
        int luas = pjg * lb;
        return luas;
    }

    public static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int p, l, t, luas, volume;

        System.out.print("Masukkan panjang: ");
        p = input.nextInt();

        System.out.print("Masukkan lebar: ");
        l = input.nextInt();

        System.out.print("Masukkan tinggi: ");
        t = input.nextInt();

        luas = hitungLuas(p, l);
        System.out.println("Luas persegi panjang adalah " + luas);

        volume = hitungVolume(t, p, l);
        System.out.println("Volume balok adalah " + volume);

        input.close();
    }
}
