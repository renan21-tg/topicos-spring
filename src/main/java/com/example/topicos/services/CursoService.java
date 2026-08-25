package com.example.topicos.services;

import java.util.List;

import com.example.topicos.entity.Curso;

public interface CursoService {
    public Curso cadastrar(Curso curso);

    public List<Curso> listar();

    public Curso buscarPorId(Long id);
}
