//Classe Discente com atributos e construtor

public class Discente extends Usuario {
    private String matricula;

    public Discente(String nome, String email, String senha, String matricula){
        super(nome, email, senha);
        setMatricula(matricula);

        Consulta.adicionarUsuario(this);
    }

    // setters e getters

    private void setMatricula(String matricula) {
        if(matricula.isEmpty())
            throw new IllegalArgumentException("Erro ao cadastrar matricula: Campo vazio.");
        if(!matricula.matches("[0-9]+"))
            throw new IllegalArgumentException("Erro ao cadastrar matricula: Nao e compativel.");
        if(matricula.length() != 6)
            throw new IllegalArgumentException("Erro ao cadastrar matricula: Quantidade de digitos invalida.");
        if(Consulta.cadastroRepetido(matricula))
            throw new RepeticaoException("Erro ao cadastrar matricula: Matricula ja existe. ");
        this.matricula = matricula;
    }
    //Metodos override

    @Override
    public String getCadastro() {
        return matricula;
    }

    @Override
    public void setLimiteReservas() {
        this.limiteReservas = 3;
    }
    @Override
    public void setLimiteEmprestimos() {
        this.limiteEmprestimos = 5;
    }

    //Regras de negocio a partir daqui

    public void checarAutorizacao() {
        if(listarEmprestimosAtraso().isEmpty())
            autorizado = true;
        else
            autorizado = false;
    }

    @Override
    public boolean isAutorizado() {
        checarAutorizacao();
        return autorizado;
    }
}
