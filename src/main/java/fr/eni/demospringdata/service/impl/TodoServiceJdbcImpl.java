package fr.eni.demospringdata.service.impl;


import fr.eni.demospringdata.bo.Person;
import fr.eni.demospringdata.bo.Todo;
import fr.eni.demospringdata.repository.TodoJdbcRepository;
import fr.eni.demospringdata.service.BusinessException;
import fr.eni.demospringdata.service.TodoService;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Implémentation "bouchon" du  ServiceTodoService en attendant d'avoir la base de donnée (on gère la liste de tâches en mémoire)
 */
@Profile("jdbc")
@Service
@AllArgsConstructor
public class TodoServiceJdbcImpl implements TodoService {
    // Dans cette implémentation c'est un repository qui va se charger de faire l'interaction avec une BD
    private TodoJdbcRepository todoJdbcRepository;

     @Override
    public List<Todo> listTodos() {
        return todoJdbcRepository.findAll();
    }

    @Override
    public List<Todo> searchTodos(String search) {
        return  todoJdbcRepository.search(search);
    }

    @Override
    public Todo addTodo(Todo todo) {
        todoJdbcRepository.create(todo);
        return todo;
    }

    @Override
    public void saveTodo(Todo todo) {
        todoJdbcRepository.update(todo);
    }

    @Override
    public void deleteTodo(Long id) {
        todoJdbcRepository.deleteById(id);
    }

    @Override
    public Todo addParticipant(Long id, Person participant) {
        return null;
    }
}