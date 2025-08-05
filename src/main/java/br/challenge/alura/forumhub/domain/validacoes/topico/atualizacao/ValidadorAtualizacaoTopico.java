package br.challenge.alura.forumhub.domain.validacoes.topico.atualizacao;

import br.challenge.alura.forumhub.dto.topico.DadosTopicoAtualizacao;

public interface ValidadorAtualizacaoTopico {

    void validar(Long id, DadosTopicoAtualizacao dadosTopicoAtualizacao);

}