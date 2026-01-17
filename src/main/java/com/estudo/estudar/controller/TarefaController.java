package com.estudo.estudar.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.estudo.estudar.entity.Tarefa;
import com.estudo.estudar.service.TarefaService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;





@RestController
@RequestMapping("/tarefas")
public class TarefaController {
    private TarefaService service;

    public TarefaController(TarefaService service) {
        this.service = service;
    }


    @PostMapping
    List<Tarefa> create(@RequestBody Tarefa tarefa){
        return service.create(tarefa);
    }


    @GetMapping
     List<Tarefa> list(){
        return service.list();
     }


    @PutMapping
    List<Tarefa> update(@RequestBody Tarefa tarefa){
      return service.update(tarefa);
    }


    @DeleteMapping("{id}")
    List<Tarefa> delete(@PathVariable("id") Long id){
       return service.delete(id);
    }


}
