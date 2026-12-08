import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LabPage extends JPanel {
    private MainFrame mainFrame;
    private JList<Laboratorio> listaLaboratorios;
    private DefaultListModel<Laboratorio> modeloLista = new DefaultListModel<>();
    private JList<Reserva> listaReservas;
    private DefaultListModel<Reserva> modeloReserva = new DefaultListModel<>();
    private JList<Equipamento> listaEquipamentos;
    private DefaultListModel<Equipamento> modeloEquipamento = new DefaultListModel<>();

    public LabPage(MainFrame mainFrame) {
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
        listaLaboratorios = new JList<>(modeloLista);

        JScrollPane scrollPane = new JScrollPane(listaLaboratorios);

        listPanel.add(scrollPane);
        add(listPanel, BorderLayout.WEST);

        // painel centro: um objeto em especifico

        JPanel labPanel = new JPanel(new GridLayout(6, 2, 20,20));

        JLabel lblNome = new JLabel("Nome");
        lblNome.setHorizontalAlignment(SwingConstants.CENTER);
        JLabel labNome = new JLabel();
        labNome.setHorizontalAlignment(SwingConstants.CENTER);
        labPanel.add(lblNome);
        labPanel.add(labNome);

        JLabel lblCentro = new JLabel("Centro");
        lblCentro.setHorizontalAlignment(SwingConstants.CENTER);
        JLabel centroNome = new JLabel();
        centroNome.setHorizontalAlignment(SwingConstants.CENTER);
        labPanel.add(lblCentro);
        labPanel.add(centroNome);

        JLabel lblDescricao = new JLabel("Descricao");
        lblDescricao.setHorizontalAlignment(SwingConstants.CENTER);
        JLabel descricaoLab = new JLabel();
        descricaoLab.setHorizontalAlignment(SwingConstants.CENTER);
        labPanel.add(lblDescricao);
        labPanel.add(descricaoLab);

        JLabel lblCapacidade = new JLabel("Capacidade");
        lblCapacidade.setHorizontalAlignment(SwingConstants.CENTER);
        JLabel capacidadeLab = new JLabel();
        capacidadeLab.setHorizontalAlignment(SwingConstants.CENTER);
        labPanel.add(lblCapacidade);
        labPanel.add(capacidadeLab);

        listaEquipamentos = new JList<>(modeloEquipamento);
        listaReservas = new JList<>(modeloReserva);

        JLabel lblEquipamento = new JLabel("Equipamentos");
        lblEquipamento.setHorizontalAlignment(SwingConstants.CENTER);
        JScrollPane equipamentosScroll = new JScrollPane(listaEquipamentos);
        labPanel.add(lblEquipamento);
        labPanel.add(equipamentosScroll);

        JLabel lblReserva = new JLabel("Reservas");
        lblReserva.setHorizontalAlignment(SwingConstants.CENTER);
        JScrollPane reservasScroll = new JScrollPane(listaReservas);
        labPanel.add(lblReserva);
        labPanel.add(reservasScroll);

        add(labPanel, BorderLayout.CENTER);

        listaLaboratorios.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Laboratorio laboratorio = listaLaboratorios.getSelectedValue();
                if (laboratorio != null) {
                    mostrarLab(laboratorio, labNome, centroNome, descricaoLab, capacidadeLab);
                    carregarListasLab(laboratorio);
                }
            }
        });

        // painel direita: criar objeto

        JPanel createPanel = new JPanel(new BorderLayout());
        createPanel.setBorder(
                BorderFactory.createEmptyBorder(30, 50, 30, 50)
        );

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 20,20));
        formPanel.setVisible(false);

        JLabel nomeLabel = new JLabel("Nome");
        nomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        JTextField nomeText = new JTextField();
        formPanel.add(nomeLabel);
        formPanel.add(nomeText);

        JLabel centroLabel = new JLabel("Centro");
        centroLabel.setHorizontalAlignment(SwingConstants.CENTER);
        List<Centro> centros = Consulta.listarCentros();
        JComboBox<Centro> centrosComboBox = new JComboBox<>();
        for(Centro centro : centros) {
            centrosComboBox.addItem(centro);
        }
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                Centro centroSelecionado = (Centro) centrosComboBox.getSelectedItem();
                centrosComboBox.removeAllItems();
                for (Centro c : Consulta.listarCentros())
                    centrosComboBox.addItem(c);
                if (centroSelecionado != null)
                    centrosComboBox.setSelectedItem(centroSelecionado);
                Laboratorio labSelecionado = listaLaboratorios.getSelectedValue();
                carregarLista();
                if (labSelecionado != null)
                    listaLaboratorios.setSelectedValue(labSelecionado, true);
            }
        });
        formPanel.add(centroLabel);
        formPanel.add(centrosComboBox);

        JLabel descricaoLabel = new JLabel("Descrição");
        descricaoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        JTextField descricaoText = new JTextField();
        formPanel.add(descricaoLabel);
        formPanel.add(descricaoText);

        JLabel capacidadeLabel = new JLabel("Capacidade");
        capacidadeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        JTextField capacidadeText = new JTextField();
        formPanel.add(capacidadeLabel);
        formPanel.add(capacidadeText);

        JButton confirmaBtn = new JButton("Confirmar");
        confirmaBtn.setFocusPainted(false);
        confirmaBtn.setEnabled(false);
        confirmaBtn.addActionListener(e-> {
            String nome = nomeText.getText();
            Centro centro = (Centro) centrosComboBox.getSelectedItem();
            String descricao = descricaoText.getText();
            String capacidade = capacidadeText.getText();
            cadastrarLaboratorio(nome, centro, descricao, capacidade, formPanel, confirmaBtn);
        });

        JButton createBtn = new JButton("Cadastrar laboratório");
        createBtn.setFocusPainted(false);
        createBtn.addActionListener(e-> {
            atualizarForm(createBtn, nomeText, descricaoText, capacidadeText);
            formPanel.setVisible(true);
            confirmaBtn.setEnabled(true);
        });

        createPanel.add(createBtn, BorderLayout.NORTH);
        createPanel.add(formPanel, BorderLayout.CENTER);
        createPanel.add(confirmaBtn, BorderLayout.SOUTH);

        atualizarForm(createBtn, nomeText, descricaoText, capacidadeText);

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

        List<Laboratorio> laboratorios = Consulta.listarTodosLaboratorios();

        for (Laboratorio laboratorio : laboratorios) {
            modeloLista.addElement(laboratorio);
        }
    }

    private void mostrarLab(Laboratorio laboratorio, JLabel labNome, JLabel centroNome, JLabel descricaoLab, JLabel capacidadeLab) {
        labNome.setText(laboratorio.getNome());
        centroNome.setText(laboratorio.getCentro().getNome());
        descricaoLab.setText(laboratorio.getDescricao());
        capacidadeLab.setText(Integer.toString(laboratorio.getCapacidade()));
    }

    private void carregarListasLab(Laboratorio laboratorio) {
        if(!modeloEquipamento.isEmpty())
            modeloEquipamento.clear();
        if(!modeloReserva.isEmpty())
            modeloReserva.clear();

        List<Equipamento> equipamentos = laboratorio.listarEquipamentos();
        List<Reserva> reservas = laboratorio.listarReservas();

        for(Equipamento equipamento : equipamentos) {
            modeloEquipamento.addElement(equipamento);
        }

        for(Reserva reserva : reservas) {
            modeloReserva.addElement(reserva);
        }
    }

    private void atualizarForm(JButton createBtn, JTextField nomeText, JTextField descricaoText, JTextField capacidadeText) {
        createBtn.setEnabled(true);
        nomeText.setText("");
        descricaoText.setText("");
        capacidadeText.setText("");
    }

    private void cadastrarLaboratorio(String nome, Centro centro, String descricao, String capacidade, JPanel formPanel, JButton confirmaBtn) {
        try {
            Gerenciador.criarLaboratorio(nome, centro, descricao, capacidade);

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
                    "Dados invalidos",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
