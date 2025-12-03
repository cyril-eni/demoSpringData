package fr.eni.demospringdata.repository;

import fr.eni.demospringdata.bo.Todo;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

import java.util.List;

public interface TodoJdbcRepository {
    List<Todo> findAll();
    List<Todo> search(String search);

    Todo create(Todo todo);

    void update(Todo todo);
    void deleteById(Long id);
}
