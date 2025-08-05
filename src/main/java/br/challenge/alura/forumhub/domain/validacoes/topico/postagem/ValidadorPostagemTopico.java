package br.challenge.alura.forumhub.domain.validacoes.topico.postagem;

import br.challenge.alura.forumhub.dto.topico.DadosTopicoPostagem;

public interface ValidadorPostagemTopico {

    void validar(DadosTopicoPostagem dadosTopicoPostagem);

}