package med.voll.api.domain.usuario;

public record DadosDetalhamentoUsuario(String login,
                                       Boolean ativo) {

    public DadosDetalhamentoUsuario(Usuario usuario){
        this(usuario.getLogin(), usuario.getAtivo());
    }
}
