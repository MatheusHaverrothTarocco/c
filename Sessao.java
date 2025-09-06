public class Sessao {
    private static int idUsuarioLogado = -1;

    public static int getIdUsuarioLogado() {
        return idUsuarioLogado;
    }

    public static void setIdUsuarioLogado(int id) {
        idUsuarioLogado = id;
    }

    public static void encerrar() {
        idUsuarioLogado = -1;
    }
}
