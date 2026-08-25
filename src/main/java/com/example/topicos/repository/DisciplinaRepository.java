package com.example.topicos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.topicos.entity.Disciplina;

public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {
    
}