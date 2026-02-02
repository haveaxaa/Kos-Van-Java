package abstractclass;

public abstract class user {

    // ===== ATRIBUT =====
    protected String nama;

    // ===== CONSTRUCTOR =====
    public user(String nama) {
        this.nama = nama;
    }

    // ===== GETTER & SETTER =====
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    // ===== ABSTRACT METHOD =====
    public abstract String getRole();
}
