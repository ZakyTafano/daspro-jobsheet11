public class pengunjungkafe25 {

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    static int hitungTotalBelanja(int... harga) {
        int total;

        total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        int total1;
        int total3;
        int total5;
        String[] tamuMeja3;

        daftarPengunjung(1, "Ali", "Budi", "Citra");
        daftarPengunjung(2, "Andi");
        daftarPengunjung(5, "Doni", "Eti", "Fahmi", "Galih");

        tamuMeja3 = new String[]{"Rina", "Sari"};
        daftarPengunjung(3, tamuMeja3);

        System.out.println();

        total1 = hitungTotalBelanja(15000);
        total3 = hitungTotalBelanja(15000, 20000, 12000);
        total5 = hitungTotalBelanja(15000, 20000, 22000, 10000, 18000);

        System.out.println("Total belanja 1 item : Rp " + total1);
        System.out.println("Total belanja 3 item : Rp " + total3);
        System.out.println("Total belanja 5 item : Rp " + total5);
    }
}