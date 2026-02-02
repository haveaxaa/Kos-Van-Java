package domain;

import abstractclass.user;

public class Penghuni extends user {

    private String noHp;
    private String noKamar;

    public Penghuni(String nama, String noHp, String noKamar) {
        super(nama); // dari abstract User
        this.noHp = noHp;
        this.noKamar = noKamar;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    public String getNoKamar() {
        return noKamar;
    }

    public void setNoKamar(String noKamar) {
        this.noKamar = noKamar;
    }

    @Override
    public String getRole() {
        return "Penghuni";
    }
}
