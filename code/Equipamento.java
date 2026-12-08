import java.util.ArrayList;
import java.util.List;

public class Equipamento {
    private String identificador;
    private String numeroPatrimonio;
    private String nome;
    private String descricao;
    private Laboratorio laboratorio;
    private List<Emprestimo> emprestimos = new ArrayList<>();

    public Equipamento(String numeroPatrimonio, String nome, String descricao, Laboratorio laboratorio){
        setNumeroPatrimonio(numeroPatrimonio);
        setNome(nome);
        setDescricao(descricao);
        setLaboratorio(laboratorio);

        identificador = Persistencia.criarIdentificadorEquipamento();

        laboratorio.adicionarEquipamento(this);
    }

    // construtor usado somente pela Persistencia ao carregar o arquivo: confia nos dados salvos
    Equipamento(String identificador, String numeroPatrimonio, String nome, String descricao, Laboratorio laboratorio){
        this.identificador = identificador;
        this.numeroPatrimonio = numeroPatrimonio;
        this.nome = nome;
        this.descricao = descricao;
        this.laboratorio = laboratorio;

        laboratorio.adicionarEquipamento(this);
    }

    // setters e getters

    private void setNumeroPatrimonio(String numeroPatrimonio) {
        if(numeroPatrimonio.isEmpty())
            throw new IllegalArgumentException("Erro ao cadastrar numero de patrimonio: Campo vazio.");
        if(!numeroPatrimonio.matches("[0-9]+"))
            throw new IllegalArgumentException("Erro ao cadastrar numero de patrimonio: Nao e compativel.");
        if(Consulta.numeroPatrimonioRepetido(numeroPatrimonio))
            throw new RepeticaoException("Erro ao cadastrar numero de patrimonio: Numero do patrimonio ja foi cadastrado.");
        this.numeroPatrimonio = numeroPatrimonio;
    }

    public void setNome(String nome) {
        if(nome.isEmpty())
            throw new IllegalArgumentException("Erro ao cadastrar nome: Campo vazio.");
        this.nome = nome;
    }

    public void setDescricao(String descricao) {
        if(descricao.isEmpty())
            throw new IllegalArgumentException("Erro ao cadastrar descricao: Campo vazio.");
        this.descricao = descricao;
    }

    public void setLaboratorio(Laboratorio laboratorio){
        if(laboratorio != null)
            this.laboratorio = laboratorio;
        else
            throw new NullPointerException("Laboratorio nao existe.");
    }

    public String getIdentificador() {
        return identificador;
    }

    public String getNumeroPatrimonio(){
        return numeroPatrimonio;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public Laboratorio getLaboratorio() {
        return laboratorio;
    }

    @Override
    public String toString() {
        return identificador + " - " + nome;
    }

    // metodos de regra de negocio

    public List<Emprestimo> listarEmprestimos(){
        return new ArrayList<Emprestimo>(this.emprestimos);
    }

    public void adicionarEmprestimo(Emprestimo emprestimo) {
        if(emprestimo != null)
            emprestimos.add(emprestimo);
        else
            throw new NullPointerException("Emprestimo nao existe.");
    }

    // pela regra de negocio, so e possivel haver um emprestimo por vez por equipamento
    // por isso, o sistema checa apenas o ultimo emprestimo do historico

    public boolean possuiEmprestimoNaoConcluido() {
        if(emprestimos.isEmpty())
            return false;
        else
            return !emprestimos.getLast().concluido();
    }
}
