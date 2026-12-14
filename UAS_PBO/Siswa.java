public class Siswa implements CetakLaporan {
    private String idSiswa;
    private String nama;
    private String jenjang;
    private String noHp;

    public Siswa(String idSiswa, String nama, String jenjang, String noHp) {
        this.idSiswa = idSiswa;
        this.nama = nama;
        this.jenjang = jenjang;
        this.noHp = noHp;
    }

    public String getIdSiswa() {
        return idSiswa;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama != null && !nama.trim().isEmpty()) {
            this.nama = nama;
        }
    }

    public String getJenjang() {
        return jenjang;
    }

    public String getNoHp() {
        return noHp;
    }

    @Override
    public void cetakRingkasan() {
        System.out.println("[PROFIL SISWA] " + idSiswa + " | " + nama + " (" + jenjang + ") | HP: " + noHp);
    }
}