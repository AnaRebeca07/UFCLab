// classe cuja funcionalidade e tornar o laboratorio e o equipamento indisponiveis

public class Manutencao extends Solicitante {
    private Centro centro;

    public Manutencao (String senha, Centro centro) {
        super(senha);
        if(!Consulta.listarCentros().contains(centro))
            throw new NullPointerException("O centro nao existe");
        this.centro = centro;

        Consulta.adicionarEquipeManutencao(this);
    }

    public Centro getCentro() {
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
