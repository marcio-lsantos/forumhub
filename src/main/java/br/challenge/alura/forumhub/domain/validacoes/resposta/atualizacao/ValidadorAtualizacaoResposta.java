package br.challenge.alura.forumhub.domain.validacoes.resposta.atualizacao;

import br.challenge.alura.forumhub.dto.resposta.DadosRespostaAtualizacao;

public interface ValidadorAtualizacaoResposta {

    void validar(Long idResposta, DadosRespostaAtualizacao dadosRespostaAtualizacao);

}
