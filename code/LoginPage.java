import javax.swing.*;
import java.awt.*;
import java.util.List;

public class LoginPage extends JPanel {
    private MainFrame mainFrame;
    private TipoUsuario tipoUsuario;

    public LoginPage(MainFrame mainFrame, TipoUsuario tipoUsuario) {
        this.mainFrame = mainFrame;
        this.tipoUsuario = tipoUsuario;

        setLayout(new BorderLayout());
        setBorder(
                BorderFactory.createEmptyBorder(30, 50, 30, 50)
        );

        if(tipoUsuario == TipoUsuario.DISCENTE || tipoUsuario == TipoUsuario.SERVIDOR) {
            JLabel loginLabel = new JLabel("Preencha os dados abaixo");
            loginLabel.setHorizontalAlignment(SwingConstants.CENTER);
            loginLabel.setFont(new Font("SansSerif", Font.PLAIN, 18));
            add(loginLabel, BorderLayout.NORTH);

            JPanel loginForm = new JPanel(new GridLayout(2, 2, 20,20));
            loginForm.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

            JLabel usuarioLabel = new JLabel("Login");
            usuarioLabel.setHorizontalAlignment(SwingConstants.CENTER);
            JTextField usuarioText = new JTextField();
            if(tipoUsuario == TipoUsuario.DISCENTE)
                usuarioText.setText("Digite a matrícula");
            else
                usuarioText.setText("Digite a SIAPE");
            loginForm.add(usuarioLabel);
            loginForm.add(usuarioText);

            JLabel senhaLabel = new JLabel("Senha");
            senhaLabel.setHorizontalAlignment(SwingConstants.CENTER);
            JTextField senhaText = new JTextField("Digite a senha");
            loginForm.add(senhaLabel);
            loginForm.add(senhaText);

            add(loginForm, BorderLayout.CENTER);

            JPanel bottomBtns = new JPanel(new FlowLayout());

            JButton homeButton = new JButton("Voltar");
            homeButton.addActionListener(e -> {
                mainFrame.showPage("HOME");
            });
            bottomBtns.add(homeButton);

            JButton confirmarLogin = new JButton("Entrar");
            confirmarLogin.addActionListener(e -> {
                Usuario usuario = Consulta.buscarUsuario(usuarioText.getText());
                // if(usuario == null)
                    // descobrir o que fazer aqui
                Sessao.atualizarSessao(usuario, tipoUsuario);
                // implementar o que fazer depois da senha correta
            });
            bottomBtns.add(confirmarLogin);

            add(bottomBtns, BorderLayout.SOUTH);
        } else {
            JPanel centroContainer = new JPanel(new GridLayout(2, 1, 20,20));

            JLabel loginLabel = new JLabel("Selecione o centro");
            loginLabel.setHorizontalAlignment(SwingConstants.CENTER);
            loginLabel.setFont(new Font("SansSerif", Font.PLAIN, 18));
            centroContainer.add(loginLabel);

            List<Centro> centros = Consulta.listarCentros();
            JComboBox<Centro> centrosComboBox = new JComboBox<>();
            for(Centro centro : centros) {
                centrosComboBox.addItem(centro);
            }
            centroContainer.add(centrosComboBox);

            add(centroContainer, BorderLayout.NORTH);

            JPanel loginForm = new JPanel(new GridLayout(1, 2, 20,20));

            JLabel senhaLabel = new JLabel("Senha");
            senhaLabel.setHorizontalAlignment(SwingConstants.CENTER);
            JTextField senhaText = new JTextField("Digite a senha");
            loginForm.add(senhaLabel);
            loginForm.add(senhaText);

            add(loginForm, BorderLayout.CENTER);

            JPanel bottomBtns = new JPanel(new FlowLayout());

            JButton homeButton = new JButton("Voltar");
            homeButton.addActionListener(e -> {
                mainFrame.showPage("HOME");
            });
            bottomBtns.add(homeButton);

            JButton confirmarLogin = new JButton("Entrar");
            confirmarLogin.addActionListener(e -> {
                Manutencao equipeManutencao = Consulta.buscarEquipeManutencao((Centro) centrosComboBox.getSelectedItem());
                // if(equipeManutencao == null)
                    // descobrir o que fazer aqui
                Sessao.atualizarSessao(equipeManutencao, tipoUsuario);
                // implementar o que fazer depois da senha correta
            });
            bottomBtns.add(confirmarLogin);

            add(bottomBtns, BorderLayout.SOUTH);
        }
    }
}
