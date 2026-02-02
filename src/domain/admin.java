package domain;

import abstractclass.user;

public class admin extends user {

    public admin(String nama) {
        super(nama);
    }

    @Override
    public String getRole() {
        return "Admin";
    }
}
