import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.io.IOException;
import java.util.List;

public class EquipPage extends JPanel {
    private MainFrame mainFrame;
    private JList<Equipamento> listaEquipamentos;
    private DefaultListModel<Equipamento> modeloLista = new DefaultListModel<>();
    private JList<Emprestimo> listaEmprestimos;
    private DefaultListModel<Emprestimo> modeloEmprestimo = new DefaultListModel<>();

    public EquipPage(MainFrame mainFrame) {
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
        listaEquipamentos = new JList<>(modeloLista);

        JScrollPane scrollPane = new JScrollPane(listaEquipamentos);

        listPanel.add(scrollPane);
        add(listPanel, BorderLayout.WEST);

        // painel centro: um objeto em especifico

        JPanel equipPanel = new JPanel(new GridLayout(5, 2, 20,20));

        JLabel lblNome = new JLabel("Nome");
        lblNome.setHorizontalAlignment(SwingConstants.CENTER);
        JLabel equipNome = new JLabel();
        equipNome.setHorizontalAlignment(SwingConstants.CENTER);
        equipPanel.add(lblNome);
        equipPanel.add(equipNome);

        JLabel lblLab = new JLabel("Centro");
        lblLab.setHorizontalAlignment(SwingConstants.CENTER);
        JLabel labNome = new JLabel();
        labNome.setHorizontalAlignment(SwingConstants.CENTER);
        equipPanel.add(lblLab);
        equipPanel.add(labNome);

        JLabel lblDescricao = new JLabel("Descricao");
        lblDescricao.setHorizontalAlignment(SwingConstants.CENTER);
        JLabel descricaoEquip = new JLabel();
        descricaoEquip.setHorizontalAlignment(SwingConstants.CENTER);
        equipPanel.add(lblDescricao);
        equipPanel.add(descricaoEquip);

        JLabel lblNumeroPatrimonio = new JLabel("Número de Patrimônio");
        lblNumeroPatrimonio.setHorizontalAlignment(SwingConstants.CENTER);
        JLabel numeroPatrimonioEquip = new JLabel();
        numeroPatrimonioEquip.setHorizontalAlignment(SwingConstants.CENTER);
        equipPanel.add(lblNumeroPatrimonio);
        equipPanel.add(numeroPatrimonioEquip);

        listaEmprestimos = new JList<>(modeloEmprestimo);

        JLabel lblEmprestimos = new JLabel("Emprestimos");
        lblEmprestimos.setHorizontalAlignment(SwingConstants.CENTER);
        JScrollPane emprestimosScroll = new JScrollPane(listaEmprestimos);
        equipPanel.add(lblEmprestimos);
        equipPanel.add(emprestimosScroll);

        add(equipPanel, BorderLayout.CENTER);

        listaEquipamentos.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Equipamento equipamento = listaEquipamentos.getSelectedValue();
                if (equipamento != null) {
                    mostrarEquip(equipamento, equipNome, labNome, descricaoEquip, numeroPatrimonioEquip);
                    carregarListasEquip(equipamento);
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

        JLabel labLabel = new JLabel("Laboratório");
        labLabel.setHorizontalAlignment(SwingConstants.CENTER);
        List<Laboratorio> laboratorios = Consulta.listarTodosLaboratorios();
        JComboBox<Laboratorio> labsComboBox = new JComboBox<>();
        for(Laboratorio laboratorio : laboratorios) {
            labsComboBox.addItem(laboratorio);
        }
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                Laboratorio labSelecionado = (Laboratorio) labsComboBox.getSelectedItem();
                labsComboBox.removeAllItems();
                for (Laboratorio l : Consulta.listarTodosLaboratorios())
                    labsComboBox.addItem(l);
                if (labSelecionado != null)
                    labsComboBox.setSelectedItem(labSelecionado);
                Equipamento equipSelecionado = listaEquipamentos.getSelectedValue();
                carregarLista();
                if (equipSelecionado != null)
                    listaEquipamentos.setSelectedValue(equipSelecionado, true);
            }
        });
        formPanel.add(labLabel);
        formPanel.add(labsComboBox);

        JLabel descricaoLabel = new JLabel("Descrição");
        descricaoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        JTextField descricaoText = new JTextField();
        formPanel.add(descricaoLabel);
        formPanel.add(descricaoText);

        JLabel numPatrimonioLabel = new JLabel("Número de Patrimônio");
        numPatrimonioLabel.setHorizontalAlignment(SwingConstants.CENTER);
        JTextField numPatrimonioText = new JTextField();
        formPanel.add(numPatrimonioLabel);
        formPanel.add(numPatrimonioText);

        JButton confirmaBtn = new JButton("Confirmar");
        confirmaBtn.setFocusPainted(false);
        confirmaBtn.setEnabled(false);
        confirmaBtn.addActionListener(e-> {
            String nome = nomeText.getText();
            Laboratorio laboratorio = (Laboratorio) labsComboBox.getSelectedItem();
            String descricao = descricaoText.getText();
            String numPatrimonio = numPatrimonioText.getText();
            cadastrarEquipamento(numPatrimonio, nome, descricao, laboratorio, formPanel, confirmaBtn);
        });

        JButton createBtn = new JButton("Cadastrar equipamento");
        createBtn.setFocusPainted(false);
        createBtn.addActionListener(e-> {
            atualizarForm(createBtn, nomeText, descricaoText, numPatrimonioText);
            formPanel.setVisible(true);
            confirmaBtn.setEnabled(true);
        });

        createPanel.add(createBtn, BorderLayout.NORTH);
        createPanel.add(formPanel, BorderLayout.CENTER);
        createPanel.add(confirmaBtn, BorderLayout.SOUTH);

        atualizarForm(createBtn, nomeText, descricaoText, numPatrimonioText);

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

        List<Equipamento> equipamentos = Consulta.listarTodosEquipamentos();

        for (Equipamento equipamento : equipamentos) {
            modeloLista.addElement(equipamento);
        }
    }

    private void mostrarEquip(Equipamento equipamento, JLabel equipNome, JLabel labNome, JLabel descricaoEquip, JLabel numeroPatrimonioEquip) {
        equipNome.setText(equipamento.getNome());
        labNome.setText(equipamento.getLaboratorio().getNome());
        descricaoEquip.setText(equipamento.getDescricao());
        numeroPatrimonioEquip.setText(equipamento.getNumeroPatrimonio());
    }

    private void carregarListasEquip(Equipamento equipamento) {
        if(!modeloEmprestimo.isEmpty())
            modeloEmprestimo.clear();

        List<Emprestimo> emprestimos = equipamento.listarEmprestimos();

        for(Emprestimo emprestimo : emprestimos) {
            modeloEmprestimo.addElement(emprestimo);
        }
    }

    private void atualizarForm(JButton createBtn, JTextField nomeText, JTextField descricaoText, JTextField numPatrimonioText) {
        createBtn.setEnabled(true);
        nomeText.setText("");
        descricaoText.setText("");
        numPatrimonioText.setText("");
    }

    private void cadastrarEquipamento(String numeroPatrimonio, String nome, String descricao, Laboratorio laboratorio, JPanel formPanel, JButton confirmaBtn) {
        try {
            Gerenciador.criarEquipamento(numeroPatrimonio, nome, descricao, laboratorio);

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
        } catch (RepeticaoException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Numero repetido",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
