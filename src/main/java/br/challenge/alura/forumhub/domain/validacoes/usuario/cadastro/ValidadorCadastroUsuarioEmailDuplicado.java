package br.challenge.alura.forumhub.domain.validacoes.usuario.cadastro;

import br.challenge.alura.forumhub.dto.usuario.DadosUsuarioCadastro;
import br.challenge.alura.forumhub.repository.UsuarioRepository;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidadorCadastroUsuarioEmailDuplicado implements ValidadorCadastroUsuario {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public void validar(DadosUsuarioCadastro dados) {
        if (usuarioRepository.existsByEmail(dados.email().trim())){
            throw new ValidationException("Já existe um usuário cadastrado com o email informado!");
        }
    }
}