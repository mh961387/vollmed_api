package med.voll.api.domain.usuario;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosCadastroUsuario(@NotBlank
                                   String usuario,
                                   @NotNull
                                   String senha) {
    public DadosCadastroUsuario(Usuario usuario){
       this(usuario.getLogin(), usuario.getSenha());
    }
}
