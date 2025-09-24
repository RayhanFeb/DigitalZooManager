import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Menjalankan aplikasi GUI di Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> new ZooFrame());
    }
}