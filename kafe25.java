import java.util.Scanner;

public class kafe25 {
    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static int hitungTotalHarga25(int pilihanMenu, int banyakItem) {
        int[] hargaItems;
        int hargaTotal;

        hargaItems = new int[]{15000, 20000, 22000, 12000, 10000, 18000};
        hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskonPromo, diskonMember;

        diskonPromo = 0;
        diskonMember = 0;

        if (kodePromo.equals("DISKON50")) {
            diskonPromo = total * 50 / 100;
        } else if (kodePromo.equals("DISKON30")) {
            diskonPromo = total * 30 / 100;
        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            diskonMember = total * 10 / 100;
        }

        return diskonPromo + diskonMember;
    }

    public static void main(String[] args) {
        Scanner sc;
        String namaPelanggan, memberInput, kodePromo, lanjut;
        boolean isMember;
        int pilihanMenu, banyakItem, totalHarga, diskon, totalBayar;

        sc = new Scanner(System.in);
        totalHarga = 0;
        lanjut = "y";

        System.out.print("Masukkan nama pelanggan: ");
        namaPelanggan = sc.nextLine();
        System.out.print("Apakah pelanggan member? (y/n): ");
        memberInput = sc.nextLine();
        isMember = memberInput.equalsIgnoreCase("y");

        Menu(namaPelanggan, isMember);

        while (lanjut.equalsIgnoreCase("y")) {
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
            pilihanMenu = sc.nextInt();

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
            } else {
                System.out.print("Masukkan jumlah item yang ingin dipesan: ");
                banyakItem = sc.nextInt();
                totalHarga += hitungTotalHarga25(pilihanMenu, banyakItem);
            }

            System.out.print("Apakah ingin memesan menu lain? (y/n): ");
            lanjut = sc.next();
        }

        System.out.print("Masukkan kode promo: ");
        kodePromo = sc.next();

        diskon = hitungDiskon(totalHarga, kodePromo, isMember);
        totalBayar = totalHarga - diskon;

        System.out.println("\n===== RINGKASAN PEMBAYARAN =====");
        System.out.println("Total harga : Rp" + totalHarga);
        System.out.println("Besar diskon: Rp" + diskon);
        System.out.println("Total bayar : Rp" + totalBayar);
        sc.close();
    }
}