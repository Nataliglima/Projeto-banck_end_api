package com.uninter.api.repositorio;

import com.uninter.api.modelo.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
