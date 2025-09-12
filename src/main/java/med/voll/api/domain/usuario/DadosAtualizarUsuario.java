package med.voll.api.domain.usuario;

import jakarta.validation.constraints.NotNull;

public record DadosAtualizarUsuario(@NotNull
                                    Integer id,
                                    @NotNull
                                    String senha) {
}
