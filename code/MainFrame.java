import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private final CardLayout cardLayout;
    private final JPanel container;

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

        LoginPage loginPage1 = new LoginPage(this, TipoUsuario.DISCENTE);
        LoginPage loginPage2 = new LoginPage(this, TipoUsuario.SERVIDOR);
        LoginPage loginPage3 = new LoginPage(this, TipoUsuario.MANUTENCAO);
        SigninPage signinPage1 = new SigninPage(this, TipoUsuario.DISCENTE);
        SigninPage signinPage2 = new SigninPage(this, TipoUsuario.SERVIDOR);
        SigninPage signinPage3 = new SigninPage(this, TipoUsuario.MANUTENCAO);

        container.add(loginPage1, "LOGIN_FORM_1");
        container.add(loginPage2, "LOGIN_FORM_2");
        container.add(loginPage3, "LOGIN_FORM_3");
        container.add(signinPage1, "SIGNIN_FORM_1");
        container.add(signinPage2, "SIGNIN_FORM_2");
        container.add(signinPage3, "SIGNIN_FORM_3");

        Dashboard dashboard = new Dashboard(this);

        container.add(dashboard, "DASHBOARD");

        add(container);

        showPage("HOME");
    }

    public void showPage(String pageName) {
        cardLayout.show(container, pageName);
    }
}
