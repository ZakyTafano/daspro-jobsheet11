import java.util.Scanner;

public class TabungKerucut25 {

    static double luasLingkaran(double r) {
        double luas;
        luas = Math.PI * r * r;
        return luas;
    }

    static double volumeTabung(double r, double t) {
        double volume;
        volume = luasLingkaran(r) * t;
        return volume;
    }

    static double luasPermukaanTabung(double r, double t) {
        double luasPermukaan;
        luasPermukaan = (2 * luasLingkaran(r)) + (2 * Math.PI * r * t);
        return luasPermukaan;
    }

    static double volumeKerucut(double r, double t) {
        double volume;
        volume = volumeTabung(r, t) / 3.0;
        return volume;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;
        double r, t, hasil;

        do {
            System.out.println("\n=== MENU PERHITUNGAN TABUNG & KERUCUT ===");
            System.out.println("1. Luas Lingkaran");
            System.out.println("2. Volume Tabung");
            System.out.println("3. Luas Permukaan Tabung");
            System.out.println("4. Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-4): ");
            pilihan = input.nextInt();

            if (pilihan == 1) {
                System.out.print("Masukkan jari-jari (r): ");
                r = input.nextDouble();
                hasil = luasLingkaran(r);
                System.out.printf("Luas Lingkaran = %.2f\n", hasil);
            } else if (pilihan == 2) {
                System.out.print("Masukkan jari-jari (r): ");
                r = input.nextDouble();
                System.out.print("Masukkan tinggi (t): ");
                t = input.nextDouble();
                hasil = volumeTabung(r, t);
                System.out.printf("Volume Tabung = %.2f\n", hasil);
            } else if (pilihan == 3) {
                System.out.print("Masukkan jari-jari (r): ");
                r = input.nextDouble();
                System.out.print("Masukkan tinggi (t): ");
                t = input.nextDouble();
                hasil = luasPermukaanTabung(r, t);
                System.out.printf("Luas Permukaan Tabung = %.2f\n", hasil);
            } else if (pilihan == 4) {
                System.out.print("Masukkan jari-jari (r): ");
                r = input.nextDouble();
                System.out.print("Masukkan tinggi (t): ");
                t = input.nextDouble();
                hasil = volumeKerucut(r, t);
                System.out.printf("Volume Kerucut = %.2f\n", hasil);
            } else if (pilihan == 0) {
                System.out.println("Program selesai. Terima kasih!");
            } else {
                System.out.println("Pilihan tidak valid, silakan coba lagi.");
            }
        } while (pilihan != 0);

        input.close();
    }
}