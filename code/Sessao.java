public class Sessao {
    private static Solicitante solicitanteAtual;

    public static void atualizarSessao(Solicitante solicitante) {
        solicitanteAtual = solicitante;
    }

    public static Solicitante getSolicitanteAtual() {
        return solicitanteAtual;
    }
}
