import javax.swing.SwingUtilities;

public class InvoiceApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InvoiceFrame().setVisible(true));
    }
}
