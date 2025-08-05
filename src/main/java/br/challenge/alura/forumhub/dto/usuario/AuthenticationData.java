package br.challenge.alura.forumhub.dto.usuario;

public record AuthenticationData(
        String login,
        String senha
) {
}