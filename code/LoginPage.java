import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.io.IOException;
import java.util.List;

public class LoginPage extends JPanel {
    private MainFrame mainFrame;

    public LoginPage(MainFrame mainFrame, TipoUsuario tipoUsuario) {
        this.mainFrame = mainFrame;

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

            JLabel usuarioLabel = new JLabel("Matrícula/SIAPE");
            usuarioLabel.setHorizontalAlignment(SwingConstants.CENTER);
            JTextField usuarioText = new JTextField();
            loginForm.add(usuarioLabel);
            loginForm.add(usuarioText);

            JLabel senhaLabel = new JLabel("Senha");
            senhaLabel.setHorizontalAlignment(SwingConstants.CENTER);
            JPasswordField senhaText = new JPasswordField();
            loginForm.add(senhaLabel);
            loginForm.add(senhaText);

            atualizarPagina(usuarioText, senhaText);

            add(loginForm, BorderLayout.CENTER);

            JPanel bottomBtns = new JPanel(new FlowLayout());

            JButton homeButton = new JButton("Voltar");
            homeButton.setFocusPainted(false);
            homeButton.addActionListener(e -> {
                mainFrame.showPage("HOME");
            });
            bottomBtns.add(homeButton);

            JButton confirmarLogin = new JButton("Entrar");
            confirmarLogin.setFocusPainted(false);
            confirmarLogin.addActionListener(e -> {
                Usuario usuario = Consulta.buscarUsuario(usuarioText.getText());
                if(usuario == null || !usuario.checarSenha(senhaText.getText())) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Cadastro ou senha incorretos, tente novamente",
                            "Bloqueado",
                            JOptionPane.ERROR_MESSAGE
                    );
                    atualizarPagina(usuarioText, senhaText);
                } else {
                    Sessao.atualizarSessao(usuario);
                    if(tipoUsuario == TipoUsuario.DISCENTE)
                        mainFrame.showPage("DASHBOARD_1");
                    else
                        mainFrame.showPage("DASHBOARD_2");
                }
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
            addComponentListener(new ComponentAdapter() {
                @Override
                public void componentShown(ComponentEvent e) {
                    Centro selecionado = (Centro) centrosComboBox.getSelectedItem();
                    centrosComboBox.removeAllItems();
                    for (Centro c : Consulta.listarCentros())
                        centrosComboBox.addItem(c);
                    if (selecionado != null)
                        centrosComboBox.setSelectedItem(selecionado);
                }
            });
            centroContainer.add(centrosComboBox);

            add(centroContainer, BorderLayout.NORTH);

            JPanel loginForm = new JPanel(new GridLayout(1, 2, 20,20));

            JLabel senhaLabel = new JLabel("Senha");
            senhaLabel.setHorizontalAlignment(SwingConstants.CENTER);
            JPasswordField senhaText = new JPasswordField();
            loginForm.add(senhaLabel);
            loginForm.add(senhaText);

            add(loginForm, BorderLayout.CENTER);

            JPanel bottomBtns = new JPanel(new FlowLayout());

            JButton homeButton = new JButton("Voltar");
            homeButton.setFocusPainted(false);
            homeButton.addActionListener(e -> {
                mainFrame.showPage("HOME");
            });
            bottomBtns.add(homeButton);

            JButton confirmarLogin = new JButton("Entrar");
            confirmarLogin.setFocusPainted(false);
            confirmarLogin.addActionListener(e -> {
                String senha = senhaText.getText();
                Manutencao equipeManutencao = Consulta.buscarEquipeManutencao((Centro) centrosComboBox.getSelectedItem());
                if(equipeManutencao == null || !equipeManutencao.checarSenha(senha)) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Senha incorreta, tente novamente",
                            "Bloqueado",
                            JOptionPane.ERROR_MESSAGE
                    );
                    atualizarPagina(senhaText);
                } else {
                    Sessao.atualizarSessao(equipeManutencao);
                    mainFrame.showPage("DASHBOARD_3");
                }
            });
            bottomBtns.add(confirmarLogin);

            add(bottomBtns, BorderLayout.SOUTH);
        }
    }

    private void atualizarPagina(JTextField usuarioText, JPasswordField senhaText) {
        usuarioText.setText("Digite o cadastro");
        senhaText.setText("");
    }

    private void atualizarPagina(JPasswordField senhaText) {
        senhaText.setText("");
    }
}
