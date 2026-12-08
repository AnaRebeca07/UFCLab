import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class GUI {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                Persistencia.carregar();
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(
                        null,
                        ex.getMessage(),
                        "ERRO",
                        JOptionPane.ERROR_MESSAGE
                );
            }
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}