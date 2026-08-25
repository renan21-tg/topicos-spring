package com.example.topicos.services;

import java.util.List;

import com.example.topicos.entity.Aluno;

public interface AlunoService {
    public Aluno cadastrar(Aluno aluno);

    public List<Aluno> listar();

    public Aluno buscarPorId(Long id);
}
