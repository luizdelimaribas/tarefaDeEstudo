package com.estudo.estudar.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.estudo.estudar.entity.Tarefa;
import com.estudo.estudar.repository.TarefaRepository;

@Service
public class TarefaService {
    private TarefaRepository repository;

    public TarefaService(TarefaRepository repository) {
        this.repository = repository;
    }
    public List<Tarefa> create(Tarefa tarefa){
       repository.save(tarefa);
       return list();
    }
    public List<Tarefa> list(){
     Sort sort = Sort.by("prioridade").and
     (Sort.by("nome")).ascending();
      return repository.findAll(sort);
    }
    public List<Tarefa> update(Tarefa tarefa){
      repository.save(tarefa);
      return list();
    }
    public List<Tarefa> delete(Long id){
        repository.deleteById(id);
       return list();
    }

}
