import java.util.ArrayList;
import java.util.List;

public class KelasLes implements CetakLaporan {
    private String kodeKelas;
    private String mataPelajaran;
    private PaketLes paket;
    private Tutor tutor;
    private List<Siswa> daftarSiswa;
    private List<SesiBelajar> daftarSesi;
    private StrategiPenilaian strategiPenilaian;
    private int jumlahReschedule;

    public KelasLes(String kodeKelas, String mataPelajaran, PaketLes paket, Tutor tutor, StrategiPenilaian strategiPenilaian) {
        this.kodeKelas = kodeKelas;
        this.mataPelajaran = mataPelajaran;
        this.paket = paket;
        this.tutor = tutor;
        this.strategiPenilaian = strategiPenilaian;
        this.daftarSiswa = new ArrayList<>();
        this.daftarSesi = new ArrayList<>();
        this.jumlahReschedule = 0;
    }

    public String getKodeKelas() {
        return kodeKelas;
    }

    public String getMataPelajaran() {
        return mataPelajaran;
    }

    public PaketLes getPaket() {
        return paket;
    }

    public Tutor getTutor() {
        return tutor;
    }

    public List<Siswa> getDaftarSiswa() {
        return daftarSiswa;
    }

    public List<SesiBelajar> getDaftarSesi() {
        return daftarSesi;
    }

    public StrategiPenilaian getStrategiPenilaian() {
        return strategiPenilaian;
    }

    public void setStrategiPenilaian(StrategiPenilaian strategiPenilaian) {
        this.strategiPenilaian = strategiPenilaian;
    }

    public boolean terdaftarDiKelas(String idSiswa) {
        for (Siswa s : daftarSiswa) {
            if (s.getIdSiswa().equalsIgnoreCase(idSiswa)) {
                return true;
            }
        }
        return false;
    }

    public boolean tambahSiswa(Siswa siswa) {
        if (terdaftarDiKelas(siswa.getIdSiswa())) {
            System.out.println("Gagal: Siswa sudah terdaftar di kelas " + kodeKelas + ".");
            return false;
        }
        if (daftarSiswa.size() >= paket.getKuotaMaksimal()) {
            System.out.println("Gagal: Kuota kelas " + kodeKelas + " (" + paket.getJenisPaket() + ") sudah penuh!");
            return false;
        }
        daftarSiswa.add(siswa);
        return true;
    }

    public boolean buatSesi(String tanggal, String materi) {
        if (daftarSesi.size() >= paket.getTotalPertemuan()) {
            System.out.println("Gagal: Jumlah pertemuan maksimal (" + paket.getTotalPertemuan() + ") sudah tercapai.");
            return false;
        }
        int pertemuanKe = daftarSesi.size() + 1;
        SesiBelajar sesiBaru = new SesiBelajar(pertemuanKe, tanggal, materi);
        daftarSesi.add(sesiBaru);
        return true;
    }

    public SesiBelajar cariSesi(int pertemuanKe) {
        for (SesiBelajar sesi : daftarSesi) {
            if (sesi.getPertemuanKe() == pertemuanKe) {
                return sesi;
            }
        }
        return null;
    }

    public boolean inputEvaluasiSesi(int pertemuanKe, String idSiswa, boolean hadir, double nilai) {
        if (!terdaftarDiKelas(idSiswa)) {
            System.out.println("Gagal: Siswa " + idSiswa + " tidak terdaftar di kelas " + kodeKelas + ".");
            return false;
        }
        if (nilai < 0 || nilai > 100) {
            System.out.println("Gagal: Nilai harus berada di rentang 0 - 100.");
            return false;
        }
        SesiBelajar sesi = cariSesi(pertemuanKe);
        if (sesi == null) {
            System.out.println("Gagal: Pertemuan ke-" + pertemuanKe + " tidak ditemukan.");
            return false;
        }
        sesi.catatKehadiranDanNilai(idSiswa, hadir, nilai);
        return true;
    }

    public boolean rescheduleSesi(int pertemuanKe, String tanggalBaru) {
        SesiBelajar sesi = cariSesi(pertemuanKe);
        if (sesi == null) {
            System.out.println("Gagal: Pertemuan ke-" + pertemuanKe + " tidak ditemukan.");
            return false;
        }
        if (!paket.bolehReschedule(jumlahReschedule)) {
            System.out.println("Ditolak! Aturan paket " + paket.getJenisPaket() + ": " + paket.getAturanPaket());
            return false;
        }
        sesi.ubahTanggal(tanggalBaru);
        jumlahReschedule++;
        System.out.println("Berhasil! Jadwal pertemuan ke-" + pertemuanKe + " diubah ke " + tanggalBaru
                + " (Total reschedule: " + jumlahReschedule + "x).");
        return true;
    }

    public double hitungNilaiAkhirSiswa(String idSiswa) {
        return strategiPenilaian.hitungNilaiAkhir(daftarSesi, idSiswa);
    }

    public String getStatusKelulusan(double nilaiAkhir) {
        return (nilaiAkhir >= 75.0) ? "LULUS" : "PERLU REMEDIAL";
    }

    @Override
    public void cetakRingkasan() {
        System.out.println("====================================================");
        System.out.println("[LAPORAN KELAS] " + kodeKelas + " - " + mataPelajaran);
        System.out.println("Paket      : " + paket.getNamaPaket() + " [" + paket.getJenisPaket() + "]");
        System.out.println("Aturan     : " + paket.getAturanPaket());
        System.out.println("Tutor      : " + tutor.getNama() + " (" + tutor.getBidangKeahlian() + ")");
        System.out.println("Kuota      : " + daftarSiswa.size() + "/" + paket.getKuotaMaksimal() + " siswa");
        System.out.println("Pertemuan  : " + daftarSesi.size() + "/" + paket.getTotalPertemuan() + " sesi terjadwal");
        System.out.println("Penilaian  : " + strategiPenilaian.getNamaStrategi());
        System.out.println("--- Daftar Sesi ---");
        if (daftarSesi.isEmpty()) {
            System.out.println("  Belum ada sesi terjadwal.");
        } else {
            for (SesiBelajar s : daftarSesi) {
                System.out.println("  Pertemuan " + s.getPertemuanKe() + " | " + s.getTanggal()
                        + " | Materi: " + s.getMateri() + " | Status: " + (s.isTerlaksana() ? "Terlaksana" : "Terjadwal"));
            }
        }
        System.out.println("--- Evaluasi Siswa ---");
        if (daftarSiswa.isEmpty()) {
            System.out.println("  Belum ada siswa terdaftar.");
        } else {
            for (Siswa siswa : daftarSiswa) {
                double nilaiAkhir = hitungNilaiAkhirSiswa(siswa.getIdSiswa());
                System.out.printf("  %s (%s) -> Nilai Akhir: %.2f [%s]%n",
                        siswa.getNama(), siswa.getIdSiswa(), nilaiAkhir, getStatusKelulusan(nilaiAkhir));
            }
        }
        System.out.println("====================================================");
    }
}