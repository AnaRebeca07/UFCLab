//Classe Manutencao com atributos e construtor, que tem a funcionalidade de tornar o laboratorio ou o equipamento indisponiveis

import java.util.NoSuchElementException;

public class Manutencao extends Solicitante {
    private Centro centro;

    public Manutencao (String senha, Centro centro) {
        super(senha);
        if(!Consulta.listarCentros().contains(centro))
            throw new NoSuchElementException("O centro nao existe");
        this.centro = centro;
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
        // nao ha limite para as emprestimos de manutencao
    }
}
