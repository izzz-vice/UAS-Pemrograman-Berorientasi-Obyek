public abstract class PaketLes {
    private String kodePaket;
    private String namaPaket;
    private int kuotaMaksimal;
    private int totalPertemuan;

    public PaketLes(String kodePaket, String namaPaket, int kuotaMaksimal, int totalPertemuan) {
        this.kodePaket = kodePaket;
        this.namaPaket = namaPaket;
        setKuotaMaksimal(kuotaMaksimal);
        setTotalPertemuan(totalPertemuan);
    }

    public String getKodePaket() {
        return kodePaket;
    }

    public String getNamaPaket() {
        return namaPaket;
    }

    public int getKuotaMaksimal() {
        return kuotaMaksimal;
    }

    public void setKuotaMaksimal(int kuotaMaksimal) {
        if (kuotaMaksimal > 0) {
            this.kuotaMaksimal = kuotaMaksimal;
        }
    }

    public int getTotalPertemuan() {
        return totalPertemuan;
    }

    public void setTotalPertemuan(int totalPertemuan) {
        if (totalPertemuan > 0) {
            this.totalPertemuan = totalPertemuan;
        }
    }

    public abstract String getJenisPaket();
    public abstract boolean bolehReschedule(int jumlahRescheduleSaatIni);
    public abstract String getAturanPaket();
}

