package fr.eni.demospringdata.service.impl;


import fr.eni.demospringdata.bo.Person;
import fr.eni.demospringdata.bo.Todo;
import fr.eni.demospringdata.repository.PersonJpaRepository;
import fr.eni.demospringdata.repository.TodoJdbcRepository;
import fr.eni.demospringdata.repository.TodoJpaRepository;
import fr.eni.demospringdata.service.TodoService;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implémentation "bouchon" du  ServiceTodoService en attendant d'avoir la base de donnée (on gère la liste de tâches en mémoire)
 */
@Profile("jpa")
@Service
@AllArgsConstructor
public class TodoServiceJpaImpl implements TodoService {
    // Dans cette implémentation c'est un repository qui va se charger de faire l'interaction avec une BD
    private TodoJpaRepository todoJpaRepository;
    private PersonJpaRepository personJpaRepository;

     @Override
    public List<Todo> listTodos() {
        return todoJpaRepository.findAll();
    }

    @Override
    public List<Todo> searchTodos(String search) {
        // TODO : implementer la recherche dans le repository
         return  List.of();
    }

    @Override
    public Todo addTodo(Todo todo) {
         /* On a mis un (cascade = CascadeType.ALL) dans Todo donc pas besoin
         // si jamais la tâche possède des sous-tâche, on sauvegarde
        if (!todo.getSousTaches().isEmpty()){
            for(Todo sousTodo : todo.getSousTaches()){
                todoJpaRepository.save(sousTodo);
            }
        }
         */

         // si jamais la tâche possède un responsable on le sauvegarde en base de donnée
        if (todo.getResponsable() != null){
            personJpaRepository.save(todo.getResponsable());
        }

        todoJpaRepository.save(todo);
        return todo;
    }

    @Override
    public void saveTodo(Todo todo) {
        todoJpaRepository.save(todo);
    }

    @Override
    public void deleteTodo(Long id) {
        todoJpaRepository.deleteById(id);
    }

    @Override
    public Todo addParticipant(Long id, Person participant) {
        Todo todo = todoJpaRepository.findById(id).orElseThrow();
        todo.getParticipants().add(participant);
        todoJpaRepository.save(todo);
        return null;
    }
}