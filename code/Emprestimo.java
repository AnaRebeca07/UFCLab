import java.time.LocalDate;

public class Emprestimo {
    private Solicitante solicitante;
    private Equipamento equipamento;
    private LocalDate dataRetirada, previsaoDevolucao;
    private enum Status {
        CONCLUIDO("CONCLUÍDO"),
        ANDAMENTO("EM ANDAMENTO"),
        ATRASO("ATRASADO");

        private final String descricao;

        Status(String descricao) {
            this.descricao = descricao;
        }

        public String getDescricao() {
            return descricao;
        }
    }
    private Status status;

    // construtor para manutencao, em que o periodo de devolucao e dado pelo proprio objeto

    public Emprestimo(Solicitante solicitante, Equipamento equipamento, LocalDate dataRetirada, LocalDate previsaoDevolucao) {
        if(solicitante != null)
            this.solicitante = solicitante;
        else
            throw new NullPointerException("Solicitante nao existe.");
        if(equipamento != null)
            this.equipamento = equipamento;
        else
            throw new NullPointerException("Equipamento nao existe.");

        if(dataRetirada == null)
            throw new IllegalArgumentException("Data nao pode ser nula.");
        if (dataRetirada.isBefore(LocalDate.now()))
            throw new IllegalArgumentException("Erro na solicitacao do emprestimo: Data de retirada do equipamento e antes da data atual. ");
        if (!dataRetirada.isBefore(previsaoDevolucao))
            throw new IllegalArgumentException("Erro na solicitacao do emprestimo: Data de retirada do equipamento e depois da previsao de devolucao");
        this.dataRetirada = dataRetirada;
        this.previsaoDevolucao = previsaoDevolucao;
        status = Status.ANDAMENTO;

        equipamento.adicionarEmprestimo(this);
        solicitante.adicionarEmprestimo(this);
    }

    // construtor para usuario, em que tem um periodo de devolucao e dado pelo sistema

    public Emprestimo(Solicitante solicitante, Equipamento equipamento, LocalDate dataRetirada) {
        if(solicitante != null)
            this.solicitante = solicitante;
        else
            throw new NullPointerException("Solicitante nao existe.");
        if(equipamento != null)
            this.equipamento = equipamento;
        else
            throw new NullPointerException("Equipamento nao existe.");

        if(dataRetirada == null)
            throw new IllegalArgumentException("Data nao pode ser nula.");
        if (dataRetirada.isBefore(LocalDate.now()))
            throw new IllegalArgumentException("Erro na solicitacao do emprestimo: Data de retirada do equipamento é antes da data atual.");
        this.dataRetirada = dataRetirada;
        this.previsaoDevolucao = dataRetirada.plusDays(15);
        status = Status.ANDAMENTO;

        equipamento.adicionarEmprestimo(this);
        solicitante.adicionarEmprestimo(this);
    }

    // construtor usado somente pela Persistencia ao carregar o arquivo: confia nos dados salvos
    // (nao rejeita datas passadas, pois emprestimos antigos tambem precisam ser recarregados)
    Emprestimo(Solicitante solicitante, Equipamento equipamento, LocalDate dataRetirada, LocalDate previsaoDevolucao, String status) {
        this.solicitante = solicitante;
        this.equipamento = equipamento;
        this.dataRetirada = dataRetirada;
        this.previsaoDevolucao = previsaoDevolucao;
        this.status = Status.valueOf(status);

        equipamento.adicionarEmprestimo(this);
        solicitante.adicionarEmprestimo(this);
    }

    // getters usados pela Persistencia para gravar o arquivo

    Solicitante getSolicitante() {
        return solicitante;
    }

    Equipamento getEquipamento() {
        return equipamento;
    }

    LocalDate getDataRetirada() {
        return dataRetirada;
    }

    LocalDate getPrevisaoDevolucao() {
        return previsaoDevolucao;
    }

    String getStatus() {
        return status.name();
    }

    @Override
    public String toString() {
        return equipamento.getNome()+ " / " + dataRetirada.toString() + "/ " + status.descricao;
    }

    // metodos de regra de negocio

    public boolean concluido() {
        return this.status == Status.CONCLUIDO;
    }

    public boolean andamento() {
        return this.status == Status.ANDAMENTO;
    }

    public boolean atraso() {
        return this.status == Status.ATRASO;
    }

    public void devolver() { status = Status.CONCLUIDO; }

    public void atualizarStatus() {
        if(concluido())
            return;
        if(LocalDate.now().isAfter(previsaoDevolucao))
            status = Status.ATRASO;
        else
            status = Status.ANDAMENTO;
    }
}
