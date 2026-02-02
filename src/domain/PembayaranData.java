package domain;

public class PembayaranData {
    private String nama;
    private String noKamar;
    private String bulan;
    private int jumlah;

    public PembayaranData(String nama, String noKamar, String bulan, int jumlah) {
        this.nama = nama;
        this.noKamar = noKamar;
        this.bulan = bulan;
        this.jumlah = jumlah;
    }

    public String getNama() { return nama; }
    public String getNoKamar() { return noKamar; }
    public String getBulan() { return bulan; }
    public int getJumlah() { return jumlah; }

    public void setBulan(String bulan) { this.bulan = bulan; }
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }
}
