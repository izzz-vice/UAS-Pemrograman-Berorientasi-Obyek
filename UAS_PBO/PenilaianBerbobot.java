import java.util.List;

public class PenilaianBerbobot implements StrategiPenilaian {
    @Override
    public double hitungNilaiAkhir(List<SesiBelajar> daftarSesi, String idSiswa) {
        int totalSesiTercatat = 0;
        int jumlahHadir = 0;
        double totalNilai = 0.0;
        int jumlahNilai = 0;

        for (SesiBelajar sesi : daftarSesi) {
            if (sesi.isTerlaksana() && sesi.adaPresensi(idSiswa)) {
                totalSesiTercatat++;
                if (sesi.isHadir(idSiswa)) {
                    jumlahHadir++;
                }
            }
            if (sesi.isTerlaksana() && sesi.adaNilai(idSiswa)) {
                totalNilai += sesi.getNilaiSiswa(idSiswa);
                jumlahNilai++;
            }
        }

        double skorKehadiran = (totalSesiTercatat == 0) ? 0.0 : ((double) jumlahHadir / totalSesiTercatat) * 100.0;
        double rataLatihan = (jumlahNilai == 0) ? 0.0 : (totalNilai / jumlahNilai);

        return (0.30 * skorKehadiran) + (0.70 * rataLatihan);
    }

    @Override
    public String getNamaStrategi() {
        return "Berbobot (30% Kehadiran + 70% Latihan)";
    }
}