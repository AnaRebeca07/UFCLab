import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Laboratorio {
    private String identificador;
    private String nome;
    private Centro centro;
    private String descricao;
    private int capacidade;
    private List<Equipamento> equipamentos = new ArrayList<>();
    private List<Reserva> reservas = new ArrayList<>();

    public Laboratorio(String nome, Centro centro, String descricao, String capacidade){
        setNome(nome);
        setCentro(centro);
        setCapacidade(capacidade);
        setDescricao(descricao);

        identificador = Persistencia.criarIdentificadorLaboratorio();

        centro.adicionarLaboratorio(this);
    }

    // construtor usado somente pela Persistencia ao carregar o arquivo: confia nos dados salvos
    Laboratorio(String identificador, String nome, Centro centro, String descricao, int capacidade){
        this.identificador = identificador;
        this.nome = nome;
        this.centro = centro;
        this.descricao = descricao;
        this.capacidade = capacidade;

        centro.adicionarLaboratorio(this);
    }

    // setters e getters

    public void setNome(String nome) {
        if(nome.isEmpty())
            throw new IllegalArgumentException("Erro ao cadastrar nome: Campo vazio.");
        this.nome = nome;
    }

    public void setCapacidade(String capacidadeTexto) {
        if(!capacidadeTexto.matches("[0-9]+"))
            throw new IllegalArgumentException("Erro ao cadastrar capacidade: Nao e compativel");
        int capacidadeInt = Integer.parseInt(capacidadeTexto);
        if(capacidadeInt <= 0 || capacidadeInt > 50)
            throw new IllegalArgumentException("Capacidade invalida.");
        this.capacidade = capacidadeInt;
    }

    public void setCentro(Centro centro) {
        if(centro != null)
            this.centro = centro;
        else
            throw new NullPointerException("Centro nao existe.");
    }

    public void setDescricao(String descricao) {
        if(descricao.isEmpty())
            throw new IllegalArgumentException("Erro ao cadastrar descricao: Campo vazio.");
        this.descricao = descricao;
    }

    public String getIdentificador() {
        return identificador;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public String getDescricao() {
        return descricao;
    }

    public Centro getCentro() {
        return centro;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return identificador + " - " + nome;
    }

    // metodos de regra de negocio

    public void adicionarEquipamento(Equipamento equipamento) {
        if(equipamento != null)
            equipamentos.add(equipamento);
        else
            throw new NullPointerException("Equipamento nao existe.");
    }

    public void removerEquipamento(Equipamento equipamento){
        if (!equipamentos.contains(equipamento))
            throw new NullPointerException("Esse equipamento nao existe ou nao pertence a esse laboratorio.");
        if(equipamento.possuiEmprestimoNaoConcluido())
            throw new RemocaoException("O equipamento possui emprestimo nao concluido e nao pode ser removido do laboratorio");
        equipamentos.remove(equipamento);
    }

    public List<Equipamento> listarEquipamentos(){
        return new ArrayList<Equipamento>(this.equipamentos);
    }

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
        List<Reserva> reservasConfirmadas = new ArrayList<>();

        for (Reserva reserva : reservas)
            if (reserva.confirmada())
                reservasConfirmadas.add(reserva);

        return reservasConfirmadas;
    }

    public boolean possuiReservaConfirmada() {
        return !listarReservasConfirmadas().isEmpty();
    }

    public List<Reserva> listarReservasConflitantesLaboratorio(LocalDate data, LocalTime horaInicio, LocalTime horaTermino) {
        List<Reserva> reservasConfirmadas = listarReservasConfirmadas();
        List<Reserva> reservasConflitantesLaboratorio = new ArrayList<>();

        for (Reserva reservasConfirmada : reservasConfirmadas) {
            if (data.equals(reservasConfirmada.getData()))
                if (horaInicio.isBefore(reservasConfirmada.getHoraTermino()) || horaTermino.isAfter(reservasConfirmada.getHoraInicio()))
                    reservasConflitantesLaboratorio.add(reservasConfirmada);
        }
        return reservasConflitantesLaboratorio;
    }

    public boolean possuiReservaConflitante(LocalDate data, LocalTime horaInicio, LocalTime horaTermino) {
        return !listarReservasConflitantesLaboratorio(data, horaInicio, horaTermino).isEmpty();
    }

    public void atualizarReservas(){
        for (Reserva reserva : reservas){
            reserva.atualizarStatus();
        }
    }
}
