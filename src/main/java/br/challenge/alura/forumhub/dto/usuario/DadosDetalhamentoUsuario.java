package br.challenge.alura.forumhub.dto.usuario;

import br.challenge.alura.forumhub.model.Usuario;

public record DadosDetalhamentoUsuario(
        Long id,
        String nome,
        String email,
        Boolean ativo
) {
    public DadosDetalhamentoUsuario(Usuario usuario) {
        this(usuario.getId(), usuario.getNome(), usuario.getEmail(), usuario.getAtivo());
    }
}

