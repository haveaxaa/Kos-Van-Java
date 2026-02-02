package relation;

import domain.LaporanMasalah;
import domain.Penghuni;
import subclass.admin;

public class PenangananLaporan {

    private LaporanMasalah laporan;
    private Penghuni penghuni;
    private admin admin;
    private String statusPenanganan; // Diproses / Selesai

    public PenangananLaporan(LaporanMasalah laporan, Penghuni penghuni, admin admin) {
        this.laporan = laporan;
        this.penghuni = penghuni;
        this.admin = admin;
        this.statusPenanganan = "Diproses";
    }

    public void selesaikanLaporan() {
        this.statusPenanganan = "Selesai";
    }

    public LaporanMasalah getLaporan() {
        return laporan;
    }

    public Penghuni getPenghuni() {
        return penghuni;
    }

    public admin getAdmin() {
        return admin;
    }

    public String getStatusPenanganan() {
        return statusPenanganan;
    }
}
