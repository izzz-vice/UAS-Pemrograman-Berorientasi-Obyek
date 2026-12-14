import java.util.List;

public interface StrategiPenilaian {
    double hitungNilaiAkhir(List<SesiBelajar> daftarSesi, String idSiswa);
    String getNamaStrategi();
}