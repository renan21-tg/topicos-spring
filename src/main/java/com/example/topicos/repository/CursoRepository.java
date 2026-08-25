package com.example.topicos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.topicos.entity.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long> {
  
}
