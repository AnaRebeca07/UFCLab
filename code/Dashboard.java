import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.io.IOException;
import java.util.List;

public class Dashboard extends JPanel {
    private MainFrame mainFrame;
    private DefaultListModel<Reserva> modeloReserva = new DefaultListModel<>();
    private DefaultListModel<Emprestimo> modeloEmprestimo = new DefaultListModel<>();

    private JLabel topLabel = new JLabel();
    private JLabel reservasLbl = new JLabel();
    private JLabel emprestimosLbl = new JLabel();

    public Dashboard(MainFrame mainFrame, TipoUsuario tipoUsuario) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        topLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(topLabel, BorderLayout.NORTH);

        // painel esquerdo: display de informações

        JPanel dadosDisplay = new JPanel(new GridLayout(4, 1, 20, 20));
        dadosDisplay.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JList<Reserva> listaReservas = new JList<>(modeloReserva);
        JList<Emprestimo> listaEmprestimos = new JList<>(modeloEmprestimo);

        reservasLbl.setHorizontalAlignment(SwingConstants.CENTER);
        emprestimosLbl.setHorizontalAlignment(SwingConstants.CENTER);

        dadosDisplay.add(reservasLbl);
        dadosDisplay.add(new JScrollPane(listaReservas));
        dadosDisplay.add(emprestimosLbl);
        dadosDisplay.add(new JScrollPane(listaEmprestimos));

        add(dadosDisplay, BorderLayout.WEST);

        // paineis central e direito: criar reserva e emprestimo
            // nao tivemos tempo para implementar
            // a ideia aqui seria criar paineis aninhados
            // inicialmente, haveria apenas um botão para criar novo chamado, sem informacao abaixo
            // ao seleciona-lo, um primeiro painel com a selecao da data desejada (para reserva)
            // ou para o tipo de equipamento desejado (para emprestimo) apareceria
            // apos selecao, mais um painel com os dados finais (laboratorios disponiveis para o intervalo desejado
            // para reserva e equipamento especifico e data de retirada para emprestimo) apareceria
            // finalmente, um botao de confirmacao acionaria a criacao dos objetos e fecharia novamente os paineis

        // finalizacao

        if (tipoUsuario == TipoUsuario.MANUTENCAO) {
            topLabel.setText("Manutenção");
            reservasLbl.setText("Laboratórios");
            emprestimosLbl.setText("Equipamentos");
        } else {
            topLabel.setText("Olá! Cheque suas reservas e empréstimos ou faça solicitações.");
            reservasLbl.setText("Reservas");
            emprestimosLbl.setText("Empréstimos");
        }

        // a sessão só existe depois do login, então os dados são lidos ao exibir a página
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                atualizar();
            }
        });

        JPanel bottomBtns = new JPanel(new FlowLayout());

        JButton homeButton = new JButton("Voltar");
        homeButton.setFocusPainted(false);
        homeButton.addActionListener(e -> {
            mainFrame.showPage("HOME");
            Sessao.atualizarSessao(null);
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

    private void atualizar() {
        Solicitante solicitante = Sessao.getSolicitanteAtual();

        modeloReserva.clear();
        modeloEmprestimo.clear();

        if (solicitante == null)
            return;

        List<Reserva> reservas = solicitante.listarReservasConfirmadas();
        List<Emprestimo> emprestimos = solicitante.listarEmprestimosAndamento();

        for (Reserva reserva : reservas)
            modeloReserva.addElement(reserva);

        for (Emprestimo emprestimo : emprestimos)
            modeloEmprestimo.addElement(emprestimo);
    }
}