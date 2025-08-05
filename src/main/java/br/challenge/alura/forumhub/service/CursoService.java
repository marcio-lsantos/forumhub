package br.challenge.alura.forumhub.service;

import br.challenge.alura.forumhub.dto.curso.DadosCursoCadastro;
import br.challenge.alura.forumhub.dto.curso.DadosDetalhamentoCurso;
import br.challenge.alura.forumhub.model.Curso;
import br.challenge.alura.forumhub.repository.CursoRepository;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    public DadosDetalhamentoCurso cadastrar(DadosCursoCadastro dados) {
        if (cursoRepository.existsByNomeIgnoreCase(dados.nome().trim())) throw new ValidationException("Já existe um curso cadastrado com o nome informado!");
        var curso = new Curso(dados);
        cursoRepository.save(curso);

        return new DadosDetalhamentoCurso(curso);
    }
}