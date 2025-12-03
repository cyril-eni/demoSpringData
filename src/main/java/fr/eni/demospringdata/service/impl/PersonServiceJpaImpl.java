package fr.eni.demospringdata.service.impl;


import fr.eni.demospringdata.bo.Person;
import fr.eni.demospringdata.repository.PersonJpaRepository;
import fr.eni.demospringdata.service.PersonService;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implémentation "bouchon" du  ServicePersonService en attendant d'avoir la base de donnée (on gère la liste de tâches en mémoire)
 */
@Profile("jpa")
@Service
@AllArgsConstructor
public class PersonServiceJpaImpl implements PersonService {
    // Dans cette implémentation c'est un repository qui va se charger de faire l'interaction avec une BD
    private PersonJpaRepository personJpaRepository;

     @Override
    public List<Person> listPersons() {
        return personJpaRepository.findAll();
    }

    @Override
    public List<Person> searchPersons(String search) {
        // TODO : implementer la recherche dans le repository
         return  List.of();
    }

    @Override
    public Person addPerson(Person person) {
        personJpaRepository.save(person);
        return person;
    }

    @Override
    public void savePerson(Person person) {
        personJpaRepository.save(person);
    }

    @Override
    public void deletePerson(Long id) {
        personJpaRepository.deleteById(id);
    }
}