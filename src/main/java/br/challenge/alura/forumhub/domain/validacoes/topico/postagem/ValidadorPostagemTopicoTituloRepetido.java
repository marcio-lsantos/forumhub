package br.challenge.alura.forumhub.domain.validacoes.topico.postagem;

import br.challenge.alura.forumhub.dto.topico.DadosTopicoPostagem;
import br.challenge.alura.forumhub.repository.TopicoRepository;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidadorPostagemTopicoTituloRepetido implements ValidadorPostagemTopico {

    @Autowired
    private TopicoRepository topicoRepository;

    @Override
    public void validar(DadosTopicoPostagem dadosTopicoPostagem) {
        if (topicoRepository.existsByTituloIgnoreCase(dadosTopicoPostagem.titulo().trim())) {
            throw new ValidationException("Já existe um tópico criado com esse título!");
        }
    }
}