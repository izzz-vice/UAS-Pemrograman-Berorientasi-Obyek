public class Tutor {
    private String idTutor;
    private String nama;
    private String bidangKeahlian;

    public Tutor(String idTutor, String nama, String bidangKeahlian) {
        this.idTutor = idTutor;
        this.nama = nama;
        this.bidangKeahlian = bidangKeahlian;
    }

    public String getIdTutor() {
        return idTutor;
    }

    public String getNama() {
        return nama;
    }

    public String getBidangKeahlian() {
        return bidangKeahlian;
    }
}