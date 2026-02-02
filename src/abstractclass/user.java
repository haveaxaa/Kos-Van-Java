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

    // ===== METHOD TAMBAHAN 1 =====
    // Mengecek apakah nama user valid
    public boolean isValidNama() {
        return nama != null && !nama.trim().isEmpty();
    }

    // ===== METHOD TAMBAHAN 2 =====
    // Menampilkan informasi user (polymorphism: memanggil getRole())
    public String getInfoUser() {
        return "Nama: " + nama + " | Role: " + getRole();
    }
}
