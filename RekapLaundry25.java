import java.util.Scanner;

public class RekapLaundry25 {

    static void inputBeratCucilan(int[][] data, String[] layanan, String[] hari) {
        Scanner sc = new Scanner(System.in);
        int i, j;

        System.out.println("\n=== INPUT DATA BERAT CUCIAN (KG) ===");
        for (i = 0; i < layanan.length; i++) {
            System.out.println("Layanan: " + layanan[i]);
            for (j = 0; j < hari.length; j++) {
                System.out.print("  " + hari[j] + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] hargaPerKg, String[] hari) {
        int i, j;

        System.out.println("\n=== REKAP BERAT CUCIAN (KG) ===");
        System.out.printf("%-15s | %-10s", "Layanan", "Harga/kg");
        for (j = 0; j < hari.length; j++) {
            System.out.printf(" | %-7s", hari[j]);
        }
        System.out.println();
        System.out.println("---------------------------------------------------------------------------------------");

        for (i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s | Rp%-8d", layanan[i], hargaPerKg[i]);
            for (j = 0; j < hari.length; j++) {
                System.out.printf(" | %-7d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total, j;

        total = 0;
        for (j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax, maxBerat, totalLayanan, i;

        idxMax = 0;
        maxBerat = totalPerLayanan(data, 0);

        for (i = 1; i < layanan.length; i++) {
            totalLayanan = totalPerLayanan(data, i);
            if (totalLayanan > maxBerat) {
                maxBerat = totalLayanan;
                idxMax = i;
            }
        }

        System.out.println("\nLayanan dengan total berat cucian tertinggi: "
                + layanan[idxMax] + " (" + maxBerat + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxHariMax, maxBeratHari, totalHari, i, j;

        idxHariMax = 0;
        maxBeratHari = 0;

        for (i = 0; i < data.length; i++) {
            maxBeratHari += data[i][0];
        }

        for (j = 1; j < data[0].length; j++) {
            totalHari = 0;
            for (i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }

        return idxHariMax;
    }

    static void hitungPendapatan(int[][] data, String[] layanan, int[] hargaPerKg) {
        int totalBerat, pendapatanLayanan, totalPendapatan, i;

        totalPendapatan = 0;
        System.out.println("\n=== PENDAPATAN PER LAYANAN ===");
        for (i = 0; i < layanan.length; i++) {
            totalBerat = totalPerLayanan(data, i);
            pendapatanLayanan = totalBerat * hargaPerKg[i];
            totalPendapatan += pendapatanLayanan;
            System.out.println(layanan[i] + " (" + totalBerat + " kg x Rp" + hargaPerKg[i]
                    + ") = Rp" + pendapatanLayanan);
        }
        System.out.println("Total pendapatan selama 6 hari: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        String[] layanan;
        int[] hargaPerKg;
        String[] hari;
        int[][] data;
        int idxHariSibuk, totalHariSibuk, i, j;

        layanan = new String[]{"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        hargaPerKg = new int[]{6000, 8000, 5000, 12000};
        hari = new String[]{"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        data = new int[][]{
            {12, 15, 10, 18, 20, 25},
            {20, 18, 22, 15, 30, 35},
            {8, 5, 10, 7, 6, 12},
            {3, 6, 2, 5, 8, 10}
        };

        tampilTabel(data, layanan, hargaPerKg, hari);

        System.out.println("\n=== TOTAL BERAT PER LAYANAN (6 HARI) ===");
        for (i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        tampilLayananTertinggi(data, layanan);

        idxHariSibuk = hariTersibuk(data);
        totalHariSibuk = 0;
        for (i = 0; i < data.length; i++) {
            totalHariSibuk += data[i][idxHariSibuk];
        }
        System.out.println("Hari tersibuk: " + hari[idxHariSibuk]
                + " (indeks ke-" + idxHariSibuk + ") dengan total " + totalHariSibuk + " kg");

        hitungPendapatan(data, layanan, hargaPerKg);
    }
}