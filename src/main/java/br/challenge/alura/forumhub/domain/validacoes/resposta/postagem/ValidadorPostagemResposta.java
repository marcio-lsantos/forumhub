package br.challenge.alura.forumhub.domain.validacoes.resposta.postagem;

import br.challenge.alura.forumhub.dto.resposta.DadosRespostaPostagem;

public interface ValidadorPostagemResposta {

    void validar(Long idTopico, DadosRespostaPostagem dadosRespostaPostagem);

}