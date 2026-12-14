import java.util.Scanner;

public class Main {
    private static int bacaInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka bulat.");
            }
        }
    }

    private static double bacaDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SistemBimbel bimbel = new SistemBimbel();
        int pilihan;

        do {
            System.out.println("\n===== SISTEM MANAJEMEN BIMBINGAN BELAJAR =====");
            System.out.println("1. Lihat Semua Data Bimbel");
            System.out.println("2. Tambah Siswa Baru");
            System.out.println("3. Daftarkan Siswa ke Kelas");
            System.out.println("4. Tambah Jadwal Sesi Belajar");
            System.out.println("5. Catat Presensi & Nilai Sesi");
            System.out.println("6. Ajukan Reschedule Sesi");
            System.out.println("7. Ubah Strategi Penilaian Kelas");
            System.out.println("8. Cetak Laporan Evaluasi & Profil");
            System.out.println("0. Keluar");
            pilihan = bacaInt(sc, "Pilih menu (0-8): ");

            switch (pilihan) {
                case 1:
                    bimbel.tampilkanDataMaster();
                    break;
                case 2:
                    System.out.print("ID Siswa (cth: S04): ");
                    String idBaru = sc.nextLine().trim();
                    System.out.print("Nama Siswa         : ");
                    String namaBaru = sc.nextLine().trim();
                    System.out.print("Jenjang (SMP/SMA)  : ");
                    String jenjang = sc.nextLine().trim();
                    System.out.print("No HP              : ");
                    String noHp = sc.nextLine().trim();
                    bimbel.tambahSiswa(idBaru, namaBaru, jenjang, noHp);
                    break;
                case 3:
                    bimbel.tampilkanDataMaster();
                    System.out.print("\nMasukkan ID Siswa  : ");
                    String idSiswa = sc.nextLine().trim();
                    System.out.print("Masukkan Kode Kelas: ");
                    String kodeKelas = sc.nextLine().trim();
                    bimbel.daftarkanSiswaKeKelas(idSiswa, kodeKelas);
                    break;
                case 4:
                    System.out.print("Kode Kelas (cth: K01/K02): ");
                    String kSesi = sc.nextLine().trim();
                    System.out.print("Tanggal (DD-MM-YYYY)     : ");
                    String tgl = sc.nextLine().trim();
                    System.out.print("Materi Pembahasan        : ");
                    String materi = sc.nextLine().trim();
                    bimbel.jadwalkanSesi(kSesi, tgl, materi);
                    break;
                case 5:
                    System.out.print("Kode Kelas    : ");
                    String kEval = sc.nextLine().trim();
                    int pert = bacaInt(sc, "Pertemuan ke- : ");
                    System.out.print("ID Siswa      : ");
                    String idEval = sc.nextLine().trim();
                    System.out.print("Hadir? (y/n)  : ");
                    boolean hadir = sc.nextLine().trim().equalsIgnoreCase("y");
                    double nilai = bacaDouble(sc, "Nilai (0-100) : ");
                    bimbel.catatEvaluasi(kEval, pert, idEval, hadir, nilai);
                    break;
                case 6:
                    System.out.print("Kode Kelas (K01=Privat, K02=Kelompok): ");
                    String kRes = sc.nextLine().trim();
                    KelasLes kelasRes = bimbel.cariKelas(kRes);
                    if (kelasRes == null) {
                        System.out.println("Kelas tidak ditemukan.");
                    } else if (kelasRes.getDaftarSesi().isEmpty()) {
                        System.out.println("Belum ada jadwal sesi di kelas " + kelasRes.getKodeKelas() + ". Buat jadwal dulu di Menu 4.");
                    } else {
                        System.out.println("\n--- JADWAL SESI KELAS " + kelasRes.getKodeKelas() + " (" + kelasRes.getMataPelajaran() + ") ---");
                        for (SesiBelajar s : kelasRes.getDaftarSesi()) {
                            System.out.println("Pertemuan " + s.getPertemuanKe() + " | " + s.getTanggal()
                                    + " | Materi: " + s.getMateri() + " | Status: " + (s.isTerlaksana() ? "Terlaksana" : "Terjadwal"));
                        }
                        int pertRes = bacaInt(sc, "\nPertemuan ke- yang mau diubah : ");
                        System.out.print("Tanggal Baru (DD-MM-YYYY)     : ");
                        String tglBaru = sc.nextLine().trim();
                        bimbel.ajukanReschedule(kRes, pertRes, tglBaru);
                    }
                    break;
                case 7:
                    System.out.print("Kode Kelas (K01/K02): ");
                    String kStrat = sc.nextLine().trim();
                    System.out.println("1. Rata-Rata Murni (100% Nilai Latihan)");
                    System.out.println("2. Berbobot (30% Kehadiran + 70% Latihan)");
                    int pilStrat = bacaInt(sc, "Pilih strategi (1/2): ");
                    bimbel.ubahStrategiKelas(kStrat, pilStrat);
                    break;
                case 8:
                    bimbel.tampilkanSemuaLaporanPolimorfik();
                    break;
                case 0:
                    System.out.println("Program selesai. Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);

        sc.close();
    }
}