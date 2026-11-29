import java.time.LocalDate;

//Classe Emprestimo com atributos e construtores com sobrecarga

public class Emprestimo {
    private Solicitante solicitante;
    private Equipamento equipamento;
    private LocalDate dataRetirada, previsaoDevolucao;
    private enum Status {
        CONCLUIDO("concluido"),
        ANDAMENTO("em andamento"),
        ATRASO("atrasado");

        private final String descricao;

        Status(String descricao) {
            this.descricao = descricao;
        }

        public String getDescricao() {
            return descricao;
        }
    }
    private Status status;

    //Construtor para manutenção, em que o periodo de devolução é dado pelo proprio objeto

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
            throw new IllegalArgumentException("Erro na solicitacao do emprestimo: Data de retirada do equipamento é antes da data atual. ");
        if (!dataRetirada.isBefore(previsaoDevolucao))
            throw new IllegalArgumentException("Erro na solicitacao do emprestimo: Data de retirada do equipamento é depois da previsao de devolucao");
        this.dataRetirada = dataRetirada;
        this.previsaoDevolucao = previsaoDevolucao;
        status = Status.ANDAMENTO;

        equipamento.adicionarEmprestimo(this);
        solicitante.adicionarEmprestimo(this);
    }

    //Construtor para Discente, em que tem um periodo de devolução é dado pelo sistem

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
            throw new IllegalArgumentException("Erro na solicitacao do emprestimo: Data de retirada do equipamento é antes da data atual. ");
        this.dataRetirada = dataRetirada;
        this.previsaoDevolucao = dataRetirada.plusDays(15);
        status = Status.ANDAMENTO;

        equipamento.adicionarEmprestimo(this);
        solicitante.adicionarEmprestimo(this);
    }

    //Regras de negocio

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
