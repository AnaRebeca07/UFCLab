public class Servidor extends Usuario{
    private String SIAPE;

    public Servidor(String nome, String email, String senha, String SIAPE){
        super(nome, email, senha);
        setSIAPE(SIAPE);

        Consulta.adicionarUsuario(this);
    }

    // construtor usado somente pela Persistencia ao carregar o arquivo: confia nos dados salvos
    Servidor(String identificador, String nome, String email, String senha, String SIAPE){
        super(identificador, nome, email, senha);
        this.SIAPE = SIAPE;

        Consulta.adicionarUsuario(this);
    }

    // setters e getters

    private void setSIAPE(String SIAPE) {
        if(SIAPE.isEmpty())
            throw new IllegalArgumentException("Erro ao cadastrar SIAPE: Campo vazio.");
        if(!SIAPE.matches("[0-9]+"))
            throw new IllegalArgumentException("Erro ao cadastrar SIAPE: Nao e compativel.");
        if(SIAPE.length() != 7)
            throw new IllegalArgumentException("Erro ao cadastrar SIAPE: Quantidade de digitos invalida.");
        if(Consulta.cadastroRepetido(SIAPE))
            throw new RepeticaoException("Erro ao cadastrar SIAPE: Cadastro ja existe. ");
        this.SIAPE = SIAPE;
    }

    @Override
    public String getCadastro() {
        return SIAPE;
    }

    @Override
    public void setLimiteReservas() {
        this.limiteReservas = 5;
    }

    @Override
    public void setLimiteEmprestimos() {
        this.limiteEmprestimos = 10;
    }
}
