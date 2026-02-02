package main;

import guiutama.Login;

public class main {

    public static void main(String[] args) {
        // Jalankan GUI di Event Dispatch Thread (WAJIB untuk Swing)
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Login().setVisible(true);
            }
        });
    }
}
