package guiadmin; // Sesuaikan dengan nama package di proyek NetBeans Anda

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Class Main sebagai titik awal menjalankan aplikasi (Ketentuan 1).
 */
public class AplikasiGuiKos {

    public static void main(String[] args) {
        // Mengatur tampilan agar sesuai dengan sistem operasi (Look and Feel)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Gagal mengatur Look and Feel: " + e.getMessage());
        }

        // Menjalankan GUI pada Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Menampilkan halaman DataKamar terlebih dahulu
                // Dalam aplikasi nyata, biasanya dimulai dari LoginFrame
                DataKamar halamanUtama = new DataKamar();
                halamanUtama.setVisible(true);
                
                // Opsional: Menampilkan pesan selamat datang
                System.out.println("Aplikasi Kos Van Java Berhasil Dijalankan.");
            }
        });
    }
}