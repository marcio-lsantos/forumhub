package br.challenge.alura.forumhub.dto.topico;

import br.challenge.alura.forumhub.dto.curso.DadosDetalhamentoCurso;

import br.challenge.alura.forumhub.dto.usuario.DadosDetalhamentoUsuario;
import br.challenge.alura.forumhub.model.Curso;
import br.challenge.alura.forumhub.model.StatusTopico;
import br.challenge.alura.forumhub.model.Topico;

import java.time.LocalDateTime;

public record DadosDetalhamentoTopico(
        Long id,
        String titulo,
        String mensagem,
        LocalDateTime dataCriacao,
        StatusTopico status,
        DadosDetalhamentoUsuario usuario,
        Curso curso
) {
    public DadosDetalhamentoTopico(Topico topico) {
        this(topico.getId(), topico.getTitulo(), topico.getMensagem(), topico.getDataCriacao(), topico.getStatus(), new DadosDetalhamentoUsuario(topico.getUsuario()), topico.getCurso());
    }

}