package br.challenge.alura.forumhub.domain.validacoes.topico.atualizacao;

import br.challenge.alura.forumhub.dto.topico.DadosTopicoAtualizacao;
import br.challenge.alura.forumhub.model.StatusTopico;
import br.challenge.alura.forumhub.repository.TopicoRepository;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidadorAtualizacaoTopicoResolvido implements ValidadorAtualizacaoTopico {

    @Autowired
    private TopicoRepository topicoRepository;

    @Override
    public void validar(Long id, DadosTopicoAtualizacao dadosTopicoAtualizacao) {
        if (StatusTopico.RESOLVIDO.equals(topicoRepository.getReferenceById(id).getStatus())){
            throw new ValidationException("Tópicos resolvidos não podem ser atualizados!");
        }
    }
}