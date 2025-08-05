package br.challenge.alura.forumhub.domain.validacoes.resposta.atualizacao;

import br.challenge.alura.forumhub.dto.resposta.DadosRespostaAtualizacao;
import br.challenge.alura.forumhub.model.StatusTopico;
import br.challenge.alura.forumhub.repository.RespostaRepository;
import br.challenge.alura.forumhub.repository.TopicoRepository;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidadorAtualizacaoRespostaTopicoResolvido implements ValidadorAtualizacaoResposta {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private RespostaRepository respostaRepository;

    @Override
    public void validar(Long idResposta, DadosRespostaAtualizacao dadosRespostaAtualizacao) {
        var resposta = respostaRepository.getReferenceById(idResposta);
        if (StatusTopico.RESOLVIDO.equals(topicoRepository.getReferenceById(resposta.getTopico().getId()).getStatus())){
            throw new ValidationException("Tópicos resolvidos não permitem edição de suas respostas!");
        }
    }
}