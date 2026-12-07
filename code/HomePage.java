import javax.swing.*;
import java.awt.*;

public class HomePage extends JPanel {
    private MainFrame mainFrame;

    public HomePage(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout());
        setBorder(
                BorderFactory.createEmptyBorder(30, 50, 30, 50)
        );

        JLabel homeLabel = new JLabel("Bem vindo!");
        homeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        homeLabel.setFont(new Font("SansSerif", Font.PLAIN, 20));
        add(homeLabel, BorderLayout.NORTH);

        JButton btnLogin = new JButton("Entrar");
        btnLogin.setFocusPainted(false);
        btnLogin.addActionListener(e -> mainFrame.showPage("LOGIN"));

        JButton btnSignin = new JButton("Cadastrar-se");
        btnSignin.setFocusPainted(false);
        btnSignin.addActionListener(e -> mainFrame.showPage("SIGNIN"));

        JPanel homeContainer = new JPanel(new GridLayout(1, 2, 20, 20));
        homeContainer.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        homeContainer.add(btnLogin);
        homeContainer.add(btnSignin);
        add(homeContainer, BorderLayout.CENTER);

        JButton btnManage = new JButton("Gerenciar sistema");
        btnManage.setFocusPainted(false);
        add(btnManage, BorderLayout.SOUTH);
    }
}
