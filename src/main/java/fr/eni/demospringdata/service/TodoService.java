package fr.eni.demospringdata.service;
import fr.eni.demospringdata.bo.Person;
import fr.eni.demospringdata.bo.Todo;
import jakarta.validation.Valid;

import java.util.List;

public interface TodoService {
    List<Todo> listTodos();
    List<Todo> searchTodos(String search);
    Todo addTodo(Todo todo);
    void saveTodo(Todo todo);
    void deleteTodo(Long id);

    Todo addParticipant(Long id, @Valid Person participant);
}