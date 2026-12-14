import java.util.ArrayList;
import java.util.List;

public class SistemBimbel {
    private List<Siswa> daftarSiswa;
    private List<Tutor> daftarTutor;
    private List<KelasLes> daftarKelas;

    public SistemBimbel() {
        this.daftarSiswa = new ArrayList<>();
        this.daftarTutor = new ArrayList<>();
        this.daftarKelas = new ArrayList<>();
        initDataAwal();
    }

    private void initDataAwal() {
        Siswa s1 = new Siswa("S01", "Izyan Ardiansyah", "SMA", "081234567890");
        Siswa s2 = new Siswa("S02", "Ilham Farisul", "SMP", "081298765432");
        Siswa s3 = new Siswa("S03", "Shevanka Bagus", "SMA", "085611223344");
        daftarSiswa.add(s1);
        daftarSiswa.add(s2);
        daftarSiswa.add(s3);

        Tutor t1 = new Tutor("T01", "Pak Hendra", "Matematika");
        Tutor t2 = new Tutor("T02", "Bu Rina", "Bahasa Inggris");
        daftarTutor.add(t1);
        daftarTutor.add(t2);

        PaketLes paketPrivat = new PaketPrivat("P-PRV", "Privat Fokus", 8, 2);
        PaketLes paketKelompok = new PaketKelompok("P-KLP", "Kelompok Reguler", 3, 8, "Senin & Kamis 16:00");

        KelasLes k1 = new KelasLes("K01", "Matematika Intensif", paketPrivat, t1, new PenilaianRataRata());
        KelasLes k2 = new KelasLes("K02", "English Conversation", paketKelompok, t2, new PenilaianBerbobot());

        daftarKelas.add(k1);
        daftarKelas.add(k2);
    }

    public Siswa cariSiswa(String idSiswa) {
        for (Siswa s : daftarSiswa) {
            if (s.getIdSiswa().equalsIgnoreCase(idSiswa)) {
                return s;
            }
        }
        return null;
    }

    public KelasLes cariKelas(String kodeKelas) {
        for (KelasLes k : daftarKelas) {
            if (k.getKodeKelas().equalsIgnoreCase(kodeKelas)) {
                return k;
            }
        }
        return null;
    }

    public void tambahSiswa(String id, String nama, String jenjang, String noHp) {
        if (cariSiswa(id) != null) {
            System.out.println("Gagal: ID Siswa " + id + " sudah digunakan.");
            return;
        }
        daftarSiswa.add(new Siswa(id, nama, jenjang, noHp));
        System.out.println("Siswa " + nama + " (" + id + ") berhasil ditambahkan.");
    }

    public void tampilkanDataMaster() {
        System.out.println("\n--- DAFTAR SISWA ---");
        for (Siswa s : daftarSiswa) {
            s.cetakRingkasan();
        }

        System.out.println("\n--- DAFTAR TUTOR ---");
        for (Tutor t : daftarTutor) {
            System.out.println(t.getIdTutor() + " | " + t.getNama() + " | Bidang: " + t.getBidangKeahlian());
        }

        System.out.println("\n--- DAFTAR KELAS ---");
        for (KelasLes k : daftarKelas) {
            System.out.println(k.getKodeKelas() + " | " + k.getMataPelajaran()
                    + " | Paket: " + k.getPaket().getJenisPaket()
                    + " | Kuota: " + k.getDaftarSiswa().size() + "/" + k.getPaket().getKuotaMaksimal()
                    + " | Tutor: " + k.getTutor().getNama());
        }

        System.out.println("\n--- DAFTAR JADWAL SESI ---");
        for (KelasLes k : daftarKelas) {
            System.out.println(k.getKodeKelas() + " - " + k.getMataPelajaran() + ":");
            if (k.getDaftarSesi().isEmpty()) {
                System.out.println("  Belum ada jadwal sesi.");
            } else {
                for (SesiBelajar s : k.getDaftarSesi()) {
                    System.out.println("  Pertemuan " + s.getPertemuanKe() + " | " + s.getTanggal()
                            + " | Materi: " + s.getMateri() + " | Status: " + (s.isTerlaksana() ? "Terlaksana" : "Terjadwal"));
                }
            }
        }
    }

    public void daftarkanSiswaKeKelas(String idSiswa, String kodeKelas) {
        Siswa siswa = cariSiswa(idSiswa);
        KelasLes kelas = cariKelas(kodeKelas);
        if (siswa == null) {
            System.out.println("Siswa dengan ID " + idSiswa + " tidak ditemukan.");
            return;
        }
        if (kelas == null) {
            System.out.println("Kelas dengan kode " + kodeKelas + " tidak ditemukan.");
            return;
        }
        if (kelas.tambahSiswa(siswa)) {
            System.out.println("Berhasil mendaftarkan " + siswa.getNama() + " ke kelas " + kelas.getMataPelajaran() + ".");
        }
    }

    public void jadwalkanSesi(String kodeKelas, String tanggal, String materi) {
        KelasLes kelas = cariKelas(kodeKelas);
        if (kelas == null) {
            System.out.println("Kelas tidak ditemukan.");
            return;
        }
        if (kelas.buatSesi(tanggal, materi)) {
            System.out.println("Sesi baru berhasil dijadwalkan di kelas " + kodeKelas + ".");
        }
    }

    public void catatEvaluasi(String kodeKelas, int pertemuanKe, String idSiswa, boolean hadir, double nilai) {
        KelasLes kelas = cariKelas(kodeKelas);
        if (kelas == null) {
            System.out.println("Kelas tidak ditemukan.");
            return;
        }
        if (kelas.inputEvaluasiSesi(pertemuanKe, idSiswa, hadir, nilai)) {
            System.out.println("Presensi dan nilai berhasil disimpan.");
        }
    }

    public void ajukanReschedule(String kodeKelas, int pertemuanKe, String tanggalBaru) {
        KelasLes kelas = cariKelas(kodeKelas);
        if (kelas == null) {
            System.out.println("Kelas tidak ditemukan.");
            return;
        }
        kelas.rescheduleSesi(pertemuanKe, tanggalBaru);
    }

    public void ubahStrategiKelas(String kodeKelas, int pilihan) {
        KelasLes kelas = cariKelas(kodeKelas);
        if (kelas == null) {
            System.out.println("Kelas tidak ditemukan.");
            return;
        }
        StrategiPenilaian strategiBaru = (pilihan == 1) ? new PenilaianRataRata() : new PenilaianBerbobot();
        kelas.setStrategiPenilaian(strategiBaru);
        System.out.println("Strategi kelas " + kodeKelas + " diubah ke: " + strategiBaru.getNamaStrategi());
    }

    public void tampilkanSemuaLaporanPolimorfik() {
        List<CetakLaporan> daftarLaporan = new ArrayList<>();
        daftarLaporan.addAll(daftarSiswa);
        daftarLaporan.addAll(daftarKelas);

        System.out.println("\n=== CETAK SEMUA LAPORAN (POLIMORFISME INTERFACE) ===");
        for (CetakLaporan item : daftarLaporan) {
            item.cetakRingkasan();
        }
    }
}