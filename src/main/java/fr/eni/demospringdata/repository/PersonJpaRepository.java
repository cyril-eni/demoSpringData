package fr.eni.demospringdata.repository;

import fr.eni.demospringdata.bo.Person;
import fr.eni.demospringdata.bo.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Lorsqu'on crée une interface qui étend JpaRepository
 * Spring va automatiquement créé une implmentationd  cette interface qui possède
 * les méthodes basiques pour les operations CRUD (save(), findAll(),...)
 */
public interface PersonJpaRepository extends JpaRepository<Person, Long> {
}
