public class HitungBalok25 {

    static int hitungLuas(int pjg, int lb) {
        int Luas;
        Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume;
        volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        int luasPermukaan;
        luasPermukaan = 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
        return luasPermukaan;
    }

    public static void main(String[] args) {
        int vol1, lp1;
        int vol2, lp2;
        int vol3, lp3;

        vol1 = hitungVolume(5, 4, 3);
        lp1 = hitungLuasPermukaanBalok(4, 3, 5);
        System.out.println("Balok 1 (4x3x5) -> Volume: " + vol1 + ", Luas Permukaan: " + lp1);

        vol2 = hitungVolume(2, 10, 5);
        lp2 = hitungLuasPermukaanBalok(10, 5, 2);
        System.out.println("Balok 2 (10x5x2) -> Volume: " + vol2 + ", Luas Permukaan: " + lp2);

        vol3 = hitungVolume(3, 6, 4);
        lp3 = hitungLuasPermukaanBalok(6, 4, 3);
        System.out.println("Balok 3 (6x4x3) -> Volume: " + vol3 + ", Luas Permukaan: " + lp3);
    }
}