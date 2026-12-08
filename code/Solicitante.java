import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public abstract class Solicitante {
    protected List<Reserva> reservas = new ArrayList<>();
    protected List<Emprestimo> emprestimos = new ArrayList<>();
    protected String identificador;
    protected String senha;
    protected int prioridade, limiteReservas, limiteEmprestimos;
    protected boolean autorizado;

    public Solicitante (String senha) {
        setSenha(senha);
        setPrioridade();
        setLimiteReservas();
        setLimiteEmprestimos();
        autorizado = true;
    }

    public boolean checarSenha(String senhaInserida) {
        return senhaInserida.equals(senha);
    }

    // setters e getters

    public void setSenha(String senha) {
        if(senha.isEmpty())
            throw new IllegalArgumentException("Erro ao cadastrar senha: Campo vazio.");
        this.senha = senha;
    }

    public abstract void setPrioridade();

    public abstract void setLimiteReservas();

    public abstract void setLimiteEmprestimos();

    public String getIdentificador() {
        return identificador;
    }

    // acesso restrito ao pacote: usado somente pela Persistencia para gravar o arquivo
    String getSenha() {
        return senha;
    }

    public int getPrioridade() {
        return prioridade;
    }

    public int getLimiteReservas() {
        return limiteReservas;
    }

    public int getLimiteEmprestimos() { return limiteEmprestimos; }

    public boolean isAutorizado() {
        return autorizado;
    }

    // metodos de regra de negocio

    public void adicionarReserva(Reserva reserva) {
        if(reserva != null)
            reservas.add(reserva);
        else
            throw new NullPointerException("Reserva nao existe.");
    }

    public List<Reserva> listarReservas(){
        atualizarReservas();
        return new ArrayList<Reserva>(this.reservas);
    }

    public List<Reserva> listarReservasConfirmadas() {
        atualizarReservas();
        List<Reserva> reservasConfirmadas = new ArrayList<>();

        for (Reserva reserva : reservas)
            if (reserva.confirmada())
                reservasConfirmadas.add(reserva);

        return reservasConfirmadas;
    }

    public List<Reserva> listarReservasConflitantesSolicitante(LocalDate data, LocalTime horaInicio, LocalTime horaTermino) {
        List<Reserva> reservasConfirmadas = listarReservasConfirmadas();
        List<Reserva> reservasConflitantesSolicitante = new ArrayList<>();

        for (Reserva reservasConfirmada : reservasConfirmadas) {
            if (data.equals(reservasConfirmada.getData()))
                if (horaInicio.isBefore(reservasConfirmada.getHoraTermino()) || horaTermino.isAfter(reservasConfirmada.getHoraInicio()))
                    reservasConflitantesSolicitante.add(reservasConfirmada);
        }
        return reservasConflitantesSolicitante;
    }

    public void adicionarEmprestimo(Emprestimo emprestimo) {
        if(emprestimo != null)
            emprestimos.add(emprestimo);
        else
            throw new NullPointerException("Emprestimo nao existe.");
    }

    public List<Emprestimo> listarEmprestimos(){
        atualizarEmprestimos();
        return emprestimos;
    }

    public List<Emprestimo> listarEmprestimosAndamento() {
        atualizarEmprestimos();
        List<Emprestimo> emprestimosAndamento = new ArrayList<>();

        for (Emprestimo emprestimo : emprestimos)
            if (emprestimo.andamento())
                emprestimosAndamento.add(emprestimo);

        return emprestimosAndamento;
    }

    public void atualizarEmprestimos(){
        for (Emprestimo emprestimo : emprestimos){
            emprestimo.atualizarStatus();
        }
    }

    public void atualizarReservas(){
        for (Reserva reserva : reservas){
            reserva.atualizarStatus();
        }
    }
}
