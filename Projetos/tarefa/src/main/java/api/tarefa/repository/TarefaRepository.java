package api.tarefa.repository;

import api.tarefa.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}