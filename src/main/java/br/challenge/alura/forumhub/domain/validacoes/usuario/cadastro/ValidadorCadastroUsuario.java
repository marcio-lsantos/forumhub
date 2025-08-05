package br.challenge.alura.forumhub.domain.validacoes.usuario.cadastro;

import br.challenge.alura.forumhub.dto.usuario.DadosUsuarioCadastro;

public interface ValidadorCadastroUsuario {

    void validar(DadosUsuarioCadastro dados);

}