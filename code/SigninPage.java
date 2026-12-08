import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.io.IOException;
import java.util.List;

public class SigninPage extends JPanel {
    private MainFrame mainFrame;

    public SigninPage(MainFrame mainFrame, TipoUsuario tipoUsuario) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout());
        setBorder(
                BorderFactory.createEmptyBorder(30, 50, 30, 50)
        );

        if(tipoUsuario == TipoUsuario.DISCENTE || tipoUsuario == TipoUsuario.SERVIDOR) {
            JLabel signinLabel = new JLabel();
            signinLabel.setHorizontalAlignment(SwingConstants.CENTER);
            signinLabel.setFont(new Font("SansSerif", Font.PLAIN, 18));
            add(signinLabel, BorderLayout.NORTH);

            JPanel signinForm = new JPanel(new GridLayout(4, 2, 20,20));
            signinForm.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

            JLabel nomeLabel = new JLabel("Nome");
            nomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
            JTextField nomeText = new JTextField();
            signinForm.add(nomeLabel);
            signinForm.add(nomeText);

            JLabel usuarioLabel = new JLabel("Matricula/SIAPE");
            usuarioLabel.setHorizontalAlignment(SwingConstants.CENTER);
            JTextField usuarioText = new JTextField();
            signinForm.add(usuarioLabel);
            signinForm.add(usuarioText);

            JLabel emailLabel = new JLabel("E-mail");
            emailLabel.setHorizontalAlignment(SwingConstants.CENTER);
            JTextField emailText = new JTextField();
            signinForm.add(emailLabel);
            signinForm.add(emailText);

            JLabel senhaLabel = new JLabel("Senha");
            senhaLabel.setHorizontalAlignment(SwingConstants.CENTER);
            JPasswordField senhaText = new JPasswordField();
            signinForm.add(senhaLabel);
            signinForm.add(senhaText);

            add(signinForm, BorderLayout.CENTER);

            JPanel bottomBtns = new JPanel(new FlowLayout());

            JButton confirmarSignin = new JButton();
            confirmarSignin.setFocusPainted(false);
            confirmarSignin.addActionListener(e -> {
                String nome = nomeText.getText();
                String email = emailText.getText();
                String senha = senhaText.getText();
                String cadastro = usuarioText.getText();

                if(tipoUsuario == TipoUsuario.DISCENTE)
                    cadastrarDiscente(nome, email, senha, cadastro, confirmarSignin);
                else
                    cadastrarServidor(nome, email, senha, cadastro, confirmarSignin);
            });

            JButton homeButton = new JButton("Voltar");
            homeButton.setFocusPainted(false);
            homeButton.addActionListener(e -> {
                mainFrame.showPage("HOME");
                atualizarPagina(signinLabel, nomeText, usuarioText, emailText, senhaText, confirmarSignin);
            });

            atualizarPagina(signinLabel, nomeText, usuarioText, emailText, senhaText, confirmarSignin);

            bottomBtns.add(homeButton);
            bottomBtns.add(confirmarSignin);

            JButton save = new JButton("Salvar");
            save.setFocusPainted(false);
            save.addActionListener(e-> {
                try{
                    Persistencia.salvar();
                    JOptionPane.showMessageDialog(
                            this,
                            "Dados salvos com sucesso"
                    );
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(
                            this,
                            ex.getMessage(),
                            "Não foi possivel salvar",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            });
            bottomBtns.add(save);

            add(bottomBtns, BorderLayout.SOUTH);
        } else {
            JPanel centroContainer = new JPanel(new GridLayout(2, 1, 20,20));

            JLabel signinLabel = new JLabel();
            signinLabel.setHorizontalAlignment(SwingConstants.CENTER);
            signinLabel.setFont(new Font("SansSerif", Font.PLAIN, 18));
            centroContainer.add(signinLabel);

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

            JPanel signinForm = new JPanel(new GridLayout(1, 2, 20,20));

            JLabel senhaLabel = new JLabel("Senha");
            senhaLabel.setHorizontalAlignment(SwingConstants.CENTER);
            JPasswordField senhaText = new JPasswordField();
            signinForm.add(senhaLabel);
            signinForm.add(senhaText);

            add(signinForm, BorderLayout.CENTER);

            JPanel bottomBtns = new JPanel(new FlowLayout());

            JButton confirmarSignin = new JButton("Cadastrar-se");
            confirmarSignin.setFocusPainted(false);
            confirmarSignin.addActionListener(e -> {
                String senha = senhaText.getText();
                Centro centro = (Centro) centrosComboBox.getSelectedItem();

                cadastrarEquipeManutencao(senha, centro, confirmarSignin);
            });

            JButton homeButton = new JButton("Voltar");
            homeButton.setFocusPainted(false);
            homeButton.addActionListener(e -> {
                mainFrame.showPage("HOME");
                atualizarPagina(signinLabel, senhaText, confirmarSignin);
            });

            atualizarPagina(signinLabel, senhaText, confirmarSignin);

            bottomBtns.add(homeButton);
            bottomBtns.add(confirmarSignin);

            JButton save = new JButton("Salvar");
            save.setFocusPainted(false);
            save.addActionListener(e-> {
                try{
                    Persistencia.salvar();
                    JOptionPane.showMessageDialog(
                            this,
                            "Dados salvos com sucesso"
                    );
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(
                            this,
                            ex.getMessage(),
                            "Não foi possivel salvar",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            });
            bottomBtns.add(save);

            add(bottomBtns, BorderLayout.SOUTH);
        }
    }

    private void cadastrarDiscente(String nome, String email, String senha, String cadastro, JButton confirmarSignin) {
        try {
            Gerenciador.criarDiscente(nome, email, senha, cadastro);

            confirmarSignin.setText("Concluida");
            confirmarSignin.setEnabled(false);

            JOptionPane.showMessageDialog(
                    this,
                    "Cadastro realizado com sucesso!"
            );
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Dados invalidos",
                    JOptionPane.ERROR_MESSAGE
            );
        } catch (RepeticaoException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Matricula duplicada",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void cadastrarServidor(String nome, String email, String senha, String cadastro, JButton confirmarSignin) {
        try {
            Gerenciador.criarServidor(nome, email, senha, cadastro);

            confirmarSignin.setText("Concluida");
            confirmarSignin.setEnabled(false);

            JOptionPane.showMessageDialog(
                    this,
                    "Cadastro realizado com sucesso!"
            );
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Dados invalidos",
                    JOptionPane.ERROR_MESSAGE
            );
        } catch (RepeticaoException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "SIAPE duplicada",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void cadastrarEquipeManutencao(String senha, Centro centro, JButton confirmarSignin) {
        try {
            Gerenciador.criarEquipeManutencao(senha, centro);

            confirmarSignin.setText("Concluida");
            confirmarSignin.setEnabled(false);

            JOptionPane.showMessageDialog(
                    this,
                    "Cadastro realizado com sucesso!"
            );
        } catch(IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Dados invalidos",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void atualizarPagina(JLabel signinLabel, JTextField nomeText, JTextField usuarioText, JTextField emailText, JPasswordField senhaText, JButton confirmarSignin) {
        signinLabel.setText("Preencha os dados abaixo");
        nomeText.setText("Digite nome e sobrenome");
        usuarioText.setText("Digite o cadastro");
        emailText.setText("Digite o e-mail institucional");
        senhaText.setText("");
        confirmarSignin.setText("Cadastrar-se");
        confirmarSignin.setEnabled(true);
    }

    private void atualizarPagina(JLabel signinLabel, JPasswordField senhaText, JButton confirmarSignin) {
        signinLabel.setText("Selecione o centro para associar-se");
        senhaText.setText("");
        confirmarSignin.setText("Cadastrar-se");
        confirmarSignin.setEnabled(true);
    }
}
