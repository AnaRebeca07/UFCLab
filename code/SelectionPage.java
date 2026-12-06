import javax.swing.*;
import java.awt.*;

public class SelectionPage extends JPanel {
    private MainFrame mainFrame;
    private Operacao operacao;

    public SelectionPage(MainFrame mainFrame, Operacao operacao) {
        this.mainFrame = mainFrame;
        this.operacao = operacao;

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
            selecionarTipoUsuario(TipoUsuario.DISCENTE);
        });
        btnContainer.add(btnDiscente);

        JButton btnServidor = new JButton("Servidor");
        btnServidor.setFocusPainted(false);
        btnServidor.addActionListener(e -> {
            selecionarTipoUsuario(TipoUsuario.SERVIDOR);
        });
        btnContainer.add(btnServidor);

        JButton btnManutencao = new JButton("Manutenção");
        btnManutencao.setFocusPainted(false);
        btnManutencao.addActionListener(e -> {
            selecionarTipoUsuario(TipoUsuario.MANUTENCAO);
        });
        btnContainer.add(btnManutencao);

        add(btnContainer, BorderLayout.CENTER);

        JButton homeButton = new JButton("Voltar ao início");
        homeButton.addActionListener(e -> {
            mainFrame.showPage("HOME");
        });
        add(homeButton, BorderLayout.SOUTH);
    }

    private void selecionarTipoUsuario(TipoUsuario tipoUsuario) {
        mainFrame.setTipoUsuario(tipoUsuario);

        if(operacao == Operacao.LOGIN) {
            mainFrame.showPage("LOGIN_FORM");
        } else {
            mainFrame.showPage("SIGNIN_FORM");
        }
    }
}
