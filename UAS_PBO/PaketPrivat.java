public class PaketPrivat extends PaketLes {
    private int batasReschedule;

    public PaketPrivat(String kodePaket, String namaPaket, int totalPertemuan, int batasReschedule) {
        super(kodePaket, namaPaket, 1, totalPertemuan);
        this.batasReschedule = batasReschedule;
    }

    public int getBatasReschedule() {
        return batasReschedule;
    }

    @Override
    public String getJenisPaket() {
        return "Privat (1-on-1)";
    }

    @Override
    public boolean bolehReschedule(int jumlahRescheduleSaatIni) {
        return jumlahRescheduleSaatIni < batasReschedule;
    }

    @Override
    public String getAturanPaket() {
        return "Maksimal 1 siswa, jadwal fleksibel (maks. reschedule " + batasReschedule + "x).";
    }
}