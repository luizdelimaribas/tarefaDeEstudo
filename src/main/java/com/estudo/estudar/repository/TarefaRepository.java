package com.estudo.estudar.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.estudo.estudar.entity.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long>{

}
