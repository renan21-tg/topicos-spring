package com.example.topicos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.topicos.entity.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
    
}