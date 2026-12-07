import java.util.ArrayList;
import java.util.List;

public class Centro {
    private String identificador;
    private String nome;
    private List<Laboratorio> laboratorios = new ArrayList<>();

    public Centro(String nome){
        setNome(nome);

        identificador = Persistencia.criarIdentificadorCentro();

        Consulta.adicionarCentro(this);
    }

    // construtor usado somente pela Persistencia ao carregar o arquivo: confia nos dados salvos
    Centro(String identificador, String nome){
        this.identificador = identificador;
        this.nome = nome;

        Consulta.adicionarCentro(this);
    }

    // setters e getters

    public void setNome(String nome) {
        if(nome.isEmpty())
            throw new IllegalArgumentException("Erro em cadastrar nome: Campo vazio.");
        this.nome = nome;
    }

    public String getIdentificador() {
        return identificador;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return nome;
    }

    // metodos de regra de negocio

    public List<Laboratorio> listarLaboratorios(){
        return new ArrayList<Laboratorio>(this.laboratorios);
    }

    public void adicionarLaboratorio(Laboratorio laboratorio) {
        if(laboratorio != null)
            laboratorios.add(laboratorio);
        else
            throw new NullPointerException("Laboratorio nao existe.");
    }

    public void removerLaboratorio(Laboratorio laboratorio) {
        if (!laboratorios.contains(laboratorio))
            throw new NullPointerException("Laboratorio nao existe ou nao pertence a esse centro.");
        if(laboratorio.possuiReservaConfirmada())
            throw new RemocaoException("O Laboratorio possui reserva confirmada e nao pode ser removido");
        laboratorios.remove(laboratorio);
    }
}
