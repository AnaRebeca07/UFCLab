import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private final CardLayout cardLayout;
    private final JPanel container;
    private TipoUsuario tipoUsuario;

    public MainFrame() {
        super("UFCLab");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        container = new JPanel(cardLayout);

        HomePage home = new HomePage(this);

        container.add(home, "HOME");

        SelectionPage loginSelectionPage = new SelectionPage(this, Operacao.LOGIN);
        SelectionPage signinSelectionPage = new SelectionPage(this, Operacao.SIGIN);

        container.add(loginSelectionPage, "LOGIN");
        container.add(signinSelectionPage, "SIGNIN");

        LoginPage loginPage = new LoginPage(this, tipoUsuario);
        SigninPage signinPage = new SigninPage(this, tipoUsuario);

        container.add(loginPage, "LOGIN_FORM");
        container.add(signinPage, "SIGNIN_FORM");

        add(container);

        showPage("HOME");
    }

    public void showPage(String pageName) {
        cardLayout.show(container, pageName);
    }

    public void setTipoUsuario(TipoUsuario tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public TipoUsuario getTipoUsuario() {
        return tipoUsuario;
    }
}
