package com.example.topicos.services;

import java.util.List;

import com.example.topicos.entity.Disciplina;

public interface DisciplinaService {
    public Disciplina cadastrar(Disciplina curso);

    public List<Disciplina> listar();

    public Disciplina buscarPorId(Long id);
}
