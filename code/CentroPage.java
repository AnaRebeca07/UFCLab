import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.io.IOException;
import java.util.List;

public class CentroPage extends JPanel {
    private MainFrame mainFrame;
    private JList<Centro> listaCentros;
    private DefaultListModel<Centro> modeloLista = new DefaultListModel<>();
    private JList<Laboratorio> listaLaboratorios;
    private DefaultListModel<Laboratorio> modeloLaboratorio = new DefaultListModel<>();

    public CentroPage(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout());
        setBorder(
                BorderFactory.createEmptyBorder(30, 50, 30, 50)
        );

        // painel esquerdo: lista dos objetos

        JPanel listPanel = new JPanel();
        listPanel.setBorder(
                BorderFactory.createEmptyBorder(30, 50, 30, 50)
        );

        carregarLista();
        listaCentros = new JList<>(modeloLista);

        JScrollPane scrollPane = new JScrollPane(listaCentros);

        listPanel.add(scrollPane);
        add(listPanel, BorderLayout.WEST);

        // painel centro: um objeto em especifico

        JPanel centroPanel = new JPanel(new GridLayout(2, 2, 20,20));

        JLabel lblNome = new JLabel("Nome");
        lblNome.setHorizontalAlignment(SwingConstants.CENTER);
        JLabel centroNome = new JLabel();
        centroNome.setHorizontalAlignment(SwingConstants.CENTER);
        centroPanel.add(lblNome);
        centroPanel.add(centroNome);

        listaLaboratorios = new JList<>(modeloLaboratorio);

        JLabel lblLaboratorio = new JLabel("Laboratorios");
        lblLaboratorio.setHorizontalAlignment(SwingConstants.CENTER);
        JScrollPane laboratoriosScroll = new JScrollPane(listaLaboratorios);
        centroPanel.add(lblLaboratorio);
        centroPanel.add(laboratoriosScroll);

        add(centroPanel, BorderLayout.CENTER);

        listaCentros.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Centro centro = listaCentros.getSelectedValue();
                if (centro != null) {
                    mostrarCentro(centro, centroNome);
                    carregarListaLab(centro);
                }
            }
        });

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                Centro centroSelecionado = listaCentros.getSelectedValue();
                carregarLista();
                if (centroSelecionado != null)
                    listaCentros.setSelectedValue(centroSelecionado, true);
            }
        });

        // painel direita: criar objeto

        JPanel createPanel = new JPanel(new BorderLayout());
        createPanel.setBorder(
                BorderFactory.createEmptyBorder(30, 50, 30, 50)
        );

        JPanel formPanel = new JPanel(new GridLayout(2, 1, 20,20));
        formPanel.setVisible(false);

        JLabel nomeLabel = new JLabel("Nome");
        nomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        JTextField nomeText = new JTextField();
        formPanel.add(nomeLabel);
        formPanel.add(nomeText);

        JButton confirmaBtn = new JButton("Confirmar");
        confirmaBtn.setFocusPainted(false);
        confirmaBtn.setEnabled(false);
        confirmaBtn.addActionListener(e-> {
            String nome = nomeText.getText();
            cadastrarCentro(nome, formPanel, confirmaBtn);
        });

        JButton createBtn = new JButton("Cadastrar centro");
        createBtn.setFocusPainted(false);
        createBtn.addActionListener(e-> {
            atualizarForm(createBtn, nomeText);
            formPanel.setVisible(true);
            confirmaBtn.setEnabled(true);
        });

        createPanel.add(createBtn, BorderLayout.NORTH);
        createPanel.add(formPanel, BorderLayout.CENTER);
        createPanel.add(confirmaBtn, BorderLayout.SOUTH);

        atualizarForm(createBtn, nomeText);

        add(createPanel, BorderLayout.EAST);

        JPanel bottomBtns = new JPanel(new FlowLayout());

        JButton homeButton = new JButton("Voltar");
        homeButton.setFocusPainted(false);
        homeButton.addActionListener(e -> {
            mainFrame.showPage("MANAGE");
        });
        bottomBtns.add(homeButton);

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

    private void carregarLista() {
        if(!modeloLista.isEmpty())
            modeloLista.clear();

        List<Centro> centros = Consulta.listarCentros();

        for (Centro centro : centros) {
            modeloLista.addElement(centro);
        }
    }

    private void mostrarCentro(Centro centro, JLabel centroNome) {
        centroNome.setText(centro.getNome());
    }

    private void carregarListaLab(Centro centro) {
        if(!modeloLaboratorio.isEmpty())
            modeloLaboratorio.clear();

        List<Laboratorio> laboratorios = centro.listarLaboratorios();

        for(Laboratorio laboratorio : laboratorios) {
            modeloLaboratorio.addElement(laboratorio);
        }
    }

    private void atualizarForm(JButton createBtn, JTextField nomeText) {
        createBtn.setEnabled(true);
        nomeText.setText("");
    }

    private void cadastrarCentro(String nome, JPanel formPanel, JButton confirmaBtn) {
        try {
            Gerenciador.criarCentro(nome);

            carregarLista();

            JOptionPane.showMessageDialog(
                    this,
                    "Cadastro realizado com sucesso!"
            );

            formPanel.setVisible(false);
            confirmaBtn.setEnabled(false);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Dado invalido",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
