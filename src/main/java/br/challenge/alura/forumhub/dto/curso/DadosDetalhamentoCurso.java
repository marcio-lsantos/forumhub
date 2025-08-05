package br.challenge.alura.forumhub.dto.curso;

import br.challenge.alura.forumhub.model.CategoriaCurso;
import br.challenge.alura.forumhub.model.Curso;

public record DadosDetalhamentoCurso(
        Long idCurso,
        String nomeCurso,
        CategoriaCurso categoriaCurso
) {
    public DadosDetalhamentoCurso(Curso curso) {
        this(curso.getId(), curso.getNome(), curso.getCategoria());
    }
}