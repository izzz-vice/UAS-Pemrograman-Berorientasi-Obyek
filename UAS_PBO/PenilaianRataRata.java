import java.util.List;

public class PenilaianRataRata implements StrategiPenilaian {
    @Override
    public double hitungNilaiAkhir(List<SesiBelajar> daftarSesi, String idSiswa) {
        double totalNilai = 0.0;
        int jumlahSesiDinilai = 0;

        for (SesiBelajar sesi : daftarSesi) {
            if (sesi.isTerlaksana() && sesi.adaNilai(idSiswa)) {
                totalNilai += sesi.getNilaiSiswa(idSiswa);
                jumlahSesiDinilai++;
            }
        }
        return (jumlahSesiDinilai == 0) ? 0.0 : (totalNilai / jumlahSesiDinilai);
    }

    @Override
    public String getNamaStrategi() {
        return "Rata-Rata Murni (100% Nilai Latihan)";
    }
}