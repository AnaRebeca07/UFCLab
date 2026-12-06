import javax.swing.*;

public class SigninPage extends JPanel {
    private MainFrame mainFrame;
    private TipoUsuario tipoUsuario;

    public SigninPage(MainFrame mainFrame, TipoUsuario tipoUsuario) {
        this.mainFrame = mainFrame;
        this.tipoUsuario = tipoUsuario;
    }
}
