import javax.swing.*;
import java.awt.*;

public class ManagePage extends JPanel {
    private MainFrame mainFrame;

    public ManagePage(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout());
        setBorder(
                BorderFactory.createEmptyBorder(30, 50, 30, 50)
        );

        JPanel senhaPanel = new JPanel(new GridLayout(1, 4, 20, 20));
        senhaPanel.setBorder(
                BorderFactory.createEmptyBorder(30, 50, 30, 50)
        );
        JPanel managePanel = new JPanel(new GridLayout(4, 1, 20,20));
        managePanel.setBorder(
                BorderFactory.createEmptyBorder(30, 50, 30, 50)
        );

        // painel senha

        JLabel senhaLabel = new JLabel("Digite a senha para continuar:");
        senhaLabel.setHorizontalAlignment(SwingConstants.CENTER);
        JPasswordField senhaText = new JPasswordField();

        JButton confirmarSenha = new JButton();
        confirmarSenha.setFocusPainted(false);
        confirmarSenha.addActionListener(e-> {
            String senha = senhaText.getText();
            if(Gerenciador.checarSenha(senha)) {
                managePanel.setVisible(true);
                confirmarSenha.setText("Concluido");
                confirmarSenha.setEnabled(false);
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Senha incorreta, tente novamente",
                        "Bloqueado",
                        JOptionPane.ERROR_MESSAGE
                );
                atualizarPagina(senhaText, confirmarSenha, managePanel);
            }
        });

        JButton homeButton = new JButton("Voltar");
        homeButton.setFocusPainted(false);
        homeButton.addActionListener(e -> {
            mainFrame.showPage("HOME");
            atualizarPagina(senhaText, confirmarSenha, managePanel);
        });

        atualizarPagina(senhaText, confirmarSenha, managePanel);

        senhaPanel.add(senhaLabel);
        senhaPanel.add(senhaText);
        senhaPanel.add(confirmarSenha);
        senhaPanel.add(homeButton);

        add(senhaPanel, BorderLayout.NORTH);

        // painel de gerenciamento

        JLabel manageLabel = new JLabel("Selecione uma opção");
        manageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        manageLabel.setFont(new Font("SansSerif", Font.PLAIN, 18));
        managePanel.add(manageLabel);

        JButton centroBtn = new JButton("Ver centros");
        centroBtn.setFocusPainted(false);
        centroBtn.addActionListener(e-> mainFrame.showPage("CENTRO"));
        managePanel.add(centroBtn);

        JButton labBtn = new JButton("Ver laboratórios");
        labBtn.setFocusPainted(false);
        labBtn.addActionListener(e-> mainFrame.showPage("LAB"));
        managePanel.add(labBtn);

        JButton equipBtn = new JButton("Ver equipamentos");
        equipBtn.setFocusPainted(false);
        equipBtn.addActionListener(e-> mainFrame.showPage("EQUIP"));
        managePanel.add(equipBtn);

        add(managePanel, BorderLayout.CENTER);
        managePanel.setVisible(false);
    }

    private void atualizarPagina(JPasswordField senhaText, JButton confirmarSenha, JPanel managePanel) {
        senhaText.setText("");
        confirmarSenha.setText("Confirmar");
        confirmarSenha.setEnabled(true);
        managePanel.setVisible(false);
    }
}
