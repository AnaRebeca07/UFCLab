import javax.swing.*;
import java.awt.*;

public class SelectionPage extends JPanel {
    private MainFrame mainFrame;

    public SelectionPage(MainFrame mainFrame, Operacao operacao) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JLabel titulo = new JLabel();
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.PLAIN, 20));
        if(operacao == Operacao.LOGIN)
            titulo.setText("Selecione uma opção para entrar");
        else
            titulo.setText("Selecione uma opção para cadastrar-se");
        add(titulo, BorderLayout.NORTH);

        JPanel btnContainer = new JPanel(new GridLayout(1, 3, 20,20));
        btnContainer.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JButton btnDiscente = new JButton("Discente");
        btnDiscente.setFocusPainted(false);
        btnDiscente.addActionListener(e -> {
            selecionarTipoUsuario(TipoUsuario.DISCENTE, operacao);
        });
        btnContainer.add(btnDiscente);

        JButton btnServidor = new JButton("Servidor");
        btnServidor.setFocusPainted(false);
        btnServidor.addActionListener(e -> {
            selecionarTipoUsuario(TipoUsuario.SERVIDOR, operacao);
        });
        btnContainer.add(btnServidor);

        JButton btnManutencao = new JButton("Manutenção");
        btnManutencao.setFocusPainted(false);
        btnManutencao.addActionListener(e -> {
            selecionarTipoUsuario(TipoUsuario.MANUTENCAO, operacao);
        });
        btnContainer.add(btnManutencao);

        add(btnContainer, BorderLayout.CENTER);

        JButton homeButton = new JButton("Voltar ao início");
        homeButton.addActionListener(e -> {
            mainFrame.showPage("HOME");
        });
        add(homeButton, BorderLayout.SOUTH);
    }

    private void selecionarTipoUsuario(TipoUsuario tipoUsuario, Operacao operacao) {
        if(operacao == Operacao.LOGIN) {
            switch (tipoUsuario) {
                case DISCENTE -> mainFrame.showPage("LOGIN_FORM_1");
                case SERVIDOR -> mainFrame.showPage("LOGIN_FORM_2");
                case MANUTENCAO -> mainFrame.showPage("LOGIN_FORM_3");
            }
        } else {
            switch (tipoUsuario) {
                case DISCENTE -> mainFrame.showPage("SIGNIN_FORM_1");
                case SERVIDOR -> mainFrame.showPage("SIGNIN_FORM_2");
                case MANUTENCAO -> mainFrame.showPage("SIGNIN_FORM_3");
            }
        }
    }
}
