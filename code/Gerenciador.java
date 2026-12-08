import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

// classe cuja funcionalidade e realizar as acoes principais do sistema

public class  Gerenciador {
    private static String senha = "UFCLab@2026.2";

    public static boolean checarSenha(String senhaInserida) {
        return senhaInserida.equals(senha);
    }

    // regra de negocio para soliciar a reserva do laboratorio

    public static Reserva solicitarReserva(Solicitante solicitante, Laboratorio laboratorio, LocalDate data, LocalTime horaInicio, LocalTime horaTermino) {
        List<Reserva> reservasConflitantesLaboratorio = laboratorio.listarReservasConflitantesLaboratorio(data, horaInicio, horaTermino);
        List<Reserva> reservasConflitantesSolicitante = solicitante.listarReservasConflitantesSolicitante(data, horaInicio, horaTermino);

        if(solicitante.getPrioridade() == 1) {
            if (!reservasConflitantesSolicitante.isEmpty())
                throw new IllegalStateException("Erro ao fazer reserva: Conflito de horario.");
            else
                for (int i = 0; i < reservasConflitantesLaboratorio.size(); i++)
                    reservasConflitantesLaboratorio.get(i).cancelar();
        } else {
            if (!reservasConflitantesLaboratorio.isEmpty())
                throw new IllegalStateException("Erro ao fazer reserva: Conflito de horario.");
            else if (!reservasConflitantesSolicitante.isEmpty())
                throw new IllegalStateException("Erro ao fazer reserva: Conflito de horario.");
            else if (!solicitante.isAutorizado())
                throw new IllegalStateException("Erro ao fazer reserva: O usuario nao tem autorizacao para fazer reservas.");
            else if (solicitante.listarReservasConfirmadas().size() == solicitante.getLimiteReservas())
                throw new IllegalStateException("Erro ao fazer reserva: Limite de reservas atingido.");
        }

        return new Reserva(solicitante, laboratorio, data, horaInicio, horaTermino);
    }

    // regra de negocio para soliciar o emprestimo de um equipamento

    public static Emprestimo solicitarEmprestimo(Solicitante solicitante, Equipamento equipamento, LocalDate dataRetirada, LocalDate previsaoDevolucao) {
        if (equipamento.possuiEmprestimoNaoConcluido())
            throw new IllegalStateException("Erro ao fazer emprestimo: O equipamento nao esta disponivel");
        else if (!solicitante.isAutorizado())
            throw new IllegalStateException("Erro ao fazer emprestimo: O usuario nao tem autorizacao para fazer emprestimos.");
        if(solicitante.getPrioridade() == 0) {
            if (solicitante.listarEmprestimos().size() == solicitante.getLimiteEmprestimos())
                throw new IllegalStateException("Erro ao fazer emprestimo: Limite de emprestimos atingido.");
        }

        if (solicitante.getPrioridade() == 1)
            return new Emprestimo(solicitante, equipamento, dataRetirada, previsaoDevolucao);
        else
            return new Emprestimo(solicitante, equipamento, dataRetirada);
    }

    public void cancelarReserva(Reserva reserva) {
        reserva.cancelar();
    }

    public void devolverEquipamento(Emprestimo emprestimo) { emprestimo.devolver(); }

    public static void criarDiscente(String nome, String email, String senha, String matricula) {
        Discente discente = new Discente(nome, email, senha, matricula);
    }

    public static void criarServidor(String nome, String email, String senha, String SIAPE) {
        Servidor servidor = new Servidor(nome, email, senha, SIAPE);
    }

    public static void criarEquipeManutencao(String senha, Centro centro) {
        Manutencao equipeManutencao = new Manutencao(senha, centro);
    }

    public static void criarLaboratorio(String nome, Centro centro, String descricao, String capacidade) {
        Laboratorio laboratorio = new Laboratorio(nome, centro, descricao, capacidade);
    }

    public static void criarEquipamento(String numeroPatrimonio, String nome, String descricao, Laboratorio laboratorio) {
        Equipamento equipamento = new Equipamento(numeroPatrimonio, nome, descricao, laboratorio);
    }

    public static void criarCentro(String nome) {
        Centro centro = new Centro(nome);
    }
}
