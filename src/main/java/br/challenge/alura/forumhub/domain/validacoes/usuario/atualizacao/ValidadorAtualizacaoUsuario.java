package br.challenge.alura.forumhub.domain.validacoes.usuario.atualizacao;

import br.challenge.alura.forumhub.dto.usuario.DadosUsuarioAtualizacao;

public interface ValidadorAtualizacaoUsuario {

    void validar(DadosUsuarioAtualizacao dados);

}