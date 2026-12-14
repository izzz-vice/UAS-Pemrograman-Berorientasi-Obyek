import java.util.HashMap;
import java.util.Map;

public class SesiBelajar {
    private int pertemuanKe;
    private String tanggal;
    private String materi;
    private boolean terlaksana;
    private Map<String, Boolean> presensiSiswa;
    private Map<String, Double> nilaiLatihan;

    public SesiBelajar(int pertemuanKe, String tanggal, String materi) {
        this.pertemuanKe = pertemuanKe;
        this.tanggal = tanggal;
        this.materi = materi;
        this.terlaksana = false;
        this.presensiSiswa = new HashMap<>();
        this.nilaiLatihan = new HashMap<>();
    }

    public void catatKehadiranDanNilai(String idSiswa, boolean hadir, double nilai) {
        this.terlaksana = true;
        this.presensiSiswa.put(idSiswa, hadir);
        this.nilaiLatihan.put(idSiswa, nilai);
    }

    public void ubahTanggal(String tanggalBaru) {
        this.tanggal = tanggalBaru;
    }

    public int getPertemuanKe() {
        return pertemuanKe;
    }

    public String getTanggal() {
        return tanggal;
    }

    public String getMateri() {
        return materi;
    }

    public boolean isTerlaksana() {
        return terlaksana;
    }

    public boolean adaPresensi(String idSiswa) {
        return presensiSiswa.containsKey(idSiswa);
    }

    public boolean isHadir(String idSiswa) {
        return presensiSiswa.getOrDefault(idSiswa, false);
    }

    public boolean adaNilai(String idSiswa) {
        return nilaiLatihan.containsKey(idSiswa);
    }

    public double getNilaiSiswa(String idSiswa) {
        return nilaiLatihan.getOrDefault(idSiswa, 0.0);
    }
}