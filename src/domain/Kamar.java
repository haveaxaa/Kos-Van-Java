package domain;

import enumtype.StatusKamar;

public class Kamar {
    private String noKamar;
    private int harga;
    private StatusKamar status;

    // constructor berparameter
    public Kamar(String noKamar, int harga, StatusKamar status) {
        this.noKamar = noKamar;
        this.harga = harga;
        this.status = status;
    }

    // getter & setter (enkapsulasi)
    public String getNoKamar() {
        return noKamar;
    }

    public int getHarga() {
        return harga;
    }

    public StatusKamar getStatus() {
        return status;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public void setStatus(StatusKamar status) {
        this.status = status;
    }

    // method tambahan
    public String toFileString() {
        return noKamar + ";" + harga + ";" + status;
    }
}
