package fr.eni.demospringdata.repository.impl;

import fr.eni.demospringdata.bo.Todo;
import fr.eni.demospringdata.repository.TodoJdbcRepository;
import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@AllArgsConstructor
public class TodoJdbcRepositoryImpl implements TodoJdbcRepository {

    /**
     * JdbcTemplate et NamedParameterJdbcTemplate sont 2 lanceurs de requêtes
     * Il existe des Beans présents dans le contexte Spring donc on peut les injecter (ici avec @AllArgsConstructor)
     */
    private JdbcTemplate jdbcTemplate;
    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    private static final String SELECT_ALL = "SELECT id, name, duedate from Todo";
    private static final String SEARCH = "SELECT id, name, duedate from Todo WHERE name like '%:search%'";
    private static final String DELETE_BY_ID = "DELETE from Todo WHERE id = ?";
    private static final String INSERT_INTO = "INSERT INTO Todo (name, duedate) VALUES (?,?)";
    private static final String UPDATE = "UPDATE Todo SET name = :name, duedate = :duedate WHERE id = :id";

    @Override
    public List<Todo> findAll() {
        // Par arpport au JDBC standard on peut récupérer directement une liste de Todo en specifiant un mapper BeanPropertyRowMapper
        return jdbcTemplate.query(SELECT_ALL, new BeanPropertyRowMapper<>(Todo.class));
    }

    @Override
    public List<Todo> search(String search) {
        MapSqlParameterSource params = new MapSqlParameterSource().addValue("search", search);
        // On peut également utiiser des variables à la place des ? via : namedParameterJdbcTemplate
        return namedParameterJdbcTemplate.query(SEARCH, params, new BeanPropertyRowMapper<>(Todo.class));
    }

    @Override
    public Todo create(Todo todo) {
        jdbcTemplate.update(INSERT_INTO, todo.getName(), todo.getDueDate());
        return todo;
    }

    @Override
    public void update(Todo todo) {
        // utilisation de paramètres nommés (moins de risque d'erreurs)
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("name", todo.getName());
        params.addValue("duedate", todo.getDueDate());
        params.addValue("id", todo.getId());
        namedParameterJdbcTemplate.update(UPDATE, params);
    }

    @Override
    public void deleteById(Long id) {
        jdbcTemplate.update(DELETE_BY_ID, id);
    }
}