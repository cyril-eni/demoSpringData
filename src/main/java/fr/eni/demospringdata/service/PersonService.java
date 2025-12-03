package fr.eni.demospringdata.service;
import fr.eni.demospringdata.bo.Person;
import fr.eni.demospringdata.bo.Todo;

import java.util.List;

public interface PersonService {
    List<Person> listPersons();
    List<Person> searchPersons(String search);
    Person addPerson(Person todo);
    void savePerson(Person todo);
    void deletePerson(Long id);
}