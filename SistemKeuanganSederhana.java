import java.util.Scanner;

public class SistemKeuanganSederhana {
    static Scanner in = new Scanner(System.in);

    static long angka(String t) { System.out.print(t); return Long.parseLong(in.nextLine().trim()); }
    static boolean ya(String t) { System.out.print(t + " (YA/TIDAK): "); return in.nextLine().trim().equalsIgnoreCase("YA"); }

    public static void main(String[] args) throws Exception {
        long awal = angka("Masukkan saldo saat ini: Rp ");
        long saldo = awal, primer = 0, darurat = 0, lain = 0;

        while (true) {
            System.out.println("\nHALO INI WAKTUNYA REKAP");
            if (!ya("Apakah ada perubahan saldo?")) {
                System.out.println("WOW KAMU KEREN (berhenti 10 menit)");
                Thread.sleep(600 * 1000);
                continue;
            }

            long x = angka("Masukkan besar perubahan: Rp ");
            if (ya("Apakah ini pengeluaran?")) {
                saldo -= x;
                if (ya("Termasuk kebutuhan primer?")) primer += x;
                else if (ya("Termasuk dana darurat?")) darurat += x;
                else lain += x;
            } else saldo += x;

            System.out.println("Saldo sekarang: Rp " + saldo);
            if (saldo > awal * 3 / 4) System.out.println("AMAN");
            else if (saldo > awal / 2) System.out.println("MULAILAH BERHEMAT");
            else if (saldo > awal / 4) System.out.println("BAHAYAAA");
            else {
                System.out.println("M-Banking TERKUNCI, isi dulu mas saldonya");
                boolean terkunci = true;
                while (terkunci) {
                    System.out.println("Menunggu 2 jam sebelum menanyakan pembukaan kunci...");
                    Thread.sleep(2L * 60 * 60 * 1000);
                    if (!ya("Apakah ingin membuka kunci M-Banking?")) continue;

                    saldo += angka("Masukkan nominal pemasukan: Rp ");
                    System.out.println("Saldo sekarang: Rp " + saldo);
                    if (saldo > awal / 4) {
                        System.out.println("M-Banking TERBUKA");
                        terkunci = false;
                    } else {
                        System.out.println("Saldo masih kurang, M-Banking tetap terkunci");
                    }
                }
            }

            System.out.println("Primer: Rp " + primer + " | Darurat: Rp " + darurat + " | Lainnya: Rp " + lain);
            System.out.println("Saldo Awal: Rp " + awal + " | Saldo Akhir: Rp " + saldo);
            System.out.println("Yayyy salam hemat!!!");
        }
    }
}
