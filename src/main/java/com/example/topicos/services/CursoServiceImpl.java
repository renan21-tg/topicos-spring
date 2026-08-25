package com.example.topicos.services;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.topicos.entity.Curso;
import com.example.topicos.repository.CursoRepository;

@Service
public class CursoServiceImpl implements CursoService {
    private final CursoRepository repo;

    public CursoServiceImpl(CursoRepository repo) {
        this.repo = repo;
    }

    @Override
    public Curso cadastrar(Curso curso) {
        if (curso == null || curso.getNome() == null || curso.getNome().isBlank() || curso.getSigla() == null || curso.getSigla().isBlank() || curso.getId() != null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dados inválidos");
        };
        return repo.save(curso);
    }

    @Override
    public List<Curso> listar() {
        return repo.findAll();
    }

    @Override
    public Curso buscarPorId(Long id) { 
        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        Optional<Curso> cursoOp = repo.findById(id);
        if (cursoOp.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso nâo encontrado");
        }
        return cursoOp.get();
    }
}
