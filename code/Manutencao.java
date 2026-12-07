// classe cuja funcionalidade e tornar o laboratorio e o equipamento indisponiveis

public class Manutencao extends Solicitante {
    private Centro centro;

    public Manutencao (String senha, Centro centro) {
        super(senha);
        if(!Consulta.listarCentros().contains(centro))
            throw new NullPointerException("O centro nao existe");
        this.centro = centro;

        identificador = Persistencia.criarIdentificadorManutencao();

        Consulta.adicionarEquipeManutencao(this);
    }

    // construtor usado somente pela Persistencia ao carregar o arquivo: confia nos dados salvos
    Manutencao (String identificador, String senha, Centro centro) {
        super(senha);
        this.identificador = identificador;
        this.centro = centro;

        Consulta.adicionarEquipeManutencao(this);
    }

    Centro getCentro() {
        return centro;
    }

    // metodos de regra de negocio

    @Override
    public void setPrioridade() {
        this.prioridade = 1;
    }

    @Override
    public void setLimiteReservas() {
        // nao ha limite para as reservas de manutencao
    }
    @Override
    public void setLimiteEmprestimos() {
        // nao ha limite para os emprestimos de manutencao
    }
}
