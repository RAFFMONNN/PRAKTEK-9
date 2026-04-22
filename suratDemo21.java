import java.util.Scanner;

public class suratDemo21 {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        stackSurat21 stack = new stackSurat21(10);

        int pilih;
        do {
            System.out.println("\n=========================================");
            System.out.println("   SISTEM MANAJEMEN SURAT IZIN MAHASISWA");
            System.out.println("=========================================");
            System.out.println("1. Terima Surat Izin");
            System.out.println("2. Proses Surat Izin");
            System.out.println("3. Lihat Surat Izin Terakhir");
            System.out.println("4. Cari Surat");
            System.out.println("5. Keluar");
            System.out.print("Pilih: ");
            pilih = scan.nextInt();
            scan.nextLine();

            switch (pilih) {

                // ── MENU 1: Terima Surat Izin ──────────────────────────
                case 1:
                    System.out.println("\n--- Terima Surat Izin ---");
                    System.out.print("Nama Mahasiswa : ");
                    String nama = scan.nextLine();

                    // Validasi input jenis izin
                    String jenisIzin = "";
                    while (!jenisIzin.equalsIgnoreCase("S") && !jenisIzin.equalsIgnoreCase("I")) {
                        System.out.print("Jenis Izin (S = Sakit / I = Izin Lain) : ");
                        jenisIzin = scan.nextLine();
                        if (!jenisIzin.equalsIgnoreCase("S") && !jenisIzin.equalsIgnoreCase("I")) {
                            System.out.println("Input tidak valid! Masukkan S atau I.");
                        }
                    }

                    System.out.print("Durasi (hari)  : ");
                    int durasi = scan.nextInt();
                    scan.nextLine();

                    surat21 suratBaru = new surat21(jenisIzin, nama, nama, jenisIzin, durasi);
                    stack.push(suratBaru);
                    break;

                // ── MENU 2: Proses Surat Izin ──────────────────────────
                case 2:
                    System.out.println("\n--- Proses Surat Izin ---");
                    surat21 diproses = stack.pop();
                    if (diproses != null) {
                        System.out.println("Memproses surat berikut:");
                        System.out.println("─────────────────────────────────────────");
                        diproses.tampilInfo();
                        System.out.println("─────────────────────────────────────────");
                        System.out.println("Status: Surat telah DIVALIDASI oleh Admin Prodi.");
                    }
                    break;

                // ── MENU 3: Lihat Surat Izin Terakhir ─────────────────
                case 3:
                    System.out.println("\n--- Surat Izin Terakhir Masuk ---");
                    surat21 terakhir = stack.peek();
                    if (terakhir != null) {
                        System.out.println("─────────────────────────────────────────");
                        terakhir.tampilInfo();
                        System.out.println("─────────────────────────────────────────");
                    }
                    break;

                // ── MENU 4: Cari Surat ─────────────────────────────────
                case 4:
                    System.out.println("\n--- Cari Surat Izin ---");
                    System.out.print("Masukkan nama mahasiswa yang dicari: ");
                    String namaCari = scan.nextLine();
                    stack.cariSurat(namaCari);
                    break;

                // ── MENU 5: Keluar ─────────────────────────────────────
                case 5:
                    System.out.println("Terima kasih. Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid! Masukkan angka 1-5.");
            }

        } while (pilih >= 1 && pilih <= 4);
    }
}