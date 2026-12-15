import java.util.Scanner;

public class BankSampah25 {

    static double[] inputSetoran(int n) {

        Scanner sc = new Scanner(System.in);
        
        double[] setoran = new double[n];
        int i;

        for (i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        int i;

        System.out.println("\n=== DAFTAR BERAT SETORAN SAMPAH ===");
        for (i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total;
        int i;

        total = 0;
        for (i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        double saldo;
        saldo = berat * hargaPerKg;
        return saldo;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int idxMax, i;

        idxMax = 0;
        for (i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n, idxTerbanyak, i;
        double hargaPerKg, totalBerat, saldoNasabah;
        double[] dataSetoran;

        hargaPerKg = 3000;

        System.out.print("Masukkan jumlah nasabah (N): ");
        n = input.nextInt();

        dataSetoran = inputSetoran(n);

        tampilSetoran(dataSetoran);

        totalBerat = totalSetoran(dataSetoran);
        System.out.println("\nTotal berat setoran seluruh nasabah: " + totalBerat + " kg");

        System.out.println("\n=== SALDO SETIAP NASABAH (Rp3.000/kg) ===");
        for (i = 0; i < dataSetoran.length; i++) {
            saldoNasabah = hitungSaldo(dataSetoran[i], hargaPerKg);
            System.out.printf("Nasabah ke-%d: Rp %.0f\n", (i + 1), saldoNasabah);
        }

        idxTerbanyak = nasabahTerbanyak(dataSetoran);
        System.out.println("\nNasabah dengan setoran terbanyak adalah Nasabah ke-" + (idxTerbanyak + 1)
                + " (indeks ke-" + idxTerbanyak + ") sebesar " + dataSetoran[idxTerbanyak] + " kg");

        input.close();
    }
}