package br.challenge.alura.forumhub.dto.topico;

public record DadosTopicoAtualizacao(
        String titulo,
        String mensagem,
        Long idCurso
) {
}