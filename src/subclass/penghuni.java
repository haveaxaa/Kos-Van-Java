package subclass;

import abstractclass.user;

public class penghuni extends user {

    public penghuni(String nama) {
        super(nama);
    }

    @Override
    public String getRole() {
        return "penghuni";
    }
}
