package br.challenge.alura.forumhub.dto.curso;

import br.challenge.alura.forumhub.model.CategoriaCurso;
import jakarta.validation.constraints.NotNull;

public record DadosCursoCadastro(
        @NotNull
        String nome,
        @NotNull
        CategoriaCurso categoriaCurso
) {
}