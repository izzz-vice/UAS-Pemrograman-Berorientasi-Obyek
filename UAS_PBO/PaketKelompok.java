public class PaketKelompok extends PaketLes {
    private String jadwalTetap;

    public PaketKelompok(String kodePaket, String namaPaket, int kuotaMaksimal, int totalPertemuan, String jadwalTetap) {
        super(kodePaket, namaPaket, kuotaMaksimal, totalPertemuan);
        this.jadwalTetap = jadwalTetap;
    }

    public String getJadwalTetap() {
        return jadwalTetap;
    }

    @Override
    public String getJenisPaket() {
        return "Kelompok";
    }

    @Override
    public boolean bolehReschedule(int jumlahRescheduleSaatIni) {
        return false;
    }

    @Override
    public String getAturanPaket() {
        return "Kuota hingga " + getKuotaMaksimal() + " siswa, jadwal tetap (" + jadwalTetap + "), tidak bisa reschedule.";
    }
}