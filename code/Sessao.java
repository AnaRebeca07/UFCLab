public class Sessao {
    private static Solicitante solicitanteAtual;
    private static TipoUsuario tipoUsuarioAtual;

    public static void atualizarSessao(Solicitante solicitante, TipoUsuario tipoUsuario) {
        solicitanteAtual = solicitante;
        tipoUsuarioAtual = tipoUsuario;
    }

    public static void limparSessao() {
        solicitanteAtual = null;
        tipoUsuarioAtual = null;
    }

    public static Solicitante getSolicitanteAtual() {
        return solicitanteAtual;
    }

    public static TipoUsuario getTipoUsuarioAtual() {
        return tipoUsuarioAtual;
    }
}
