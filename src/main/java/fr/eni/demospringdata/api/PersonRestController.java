package fr.eni.demospringdata.api;


import fr.eni.demospringdata.bo.Person;
import fr.eni.demospringdata.service.PersonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * Documentation d'API ajoutée via les annotations @Tag, @Operation
 * Possibilité de le faire à partir de la JvaDoc : https://springdoc.org/#javadoc-support
 */
@Tag(name = "Person")
@RestController
@CrossOrigin
@RequestMapping("/person")
public class PersonRestController {
    @Autowired
    PersonService personService;

    /**
     * Sur mon Get, j'ajoute l'option d'avoir un filtre de recherche : http://localhost:8080/person?search=eni
     * Si je veux ajouter un paramètre optionnel , ne pas oublier de mettre @RequestParam(required = false)     *
     */
    @GetMapping
    @Operation(summary = "lister ou chercher parmis les personnes")
    public List<Person> getPersons(@RequestParam(required = false) String search){
        return personService.listPersons();
    }

    /**
     * @RequestBody : permet d'affecter les attributs de l'argument Person avec les attributs JSON de la requête HTTP
     * Si on ouble cette annotation, on va avoir un objet Person vide
     * Si besoin de récupérer un fichier (envoyer avec un input type="file") : @RequestParam("file") MultipartFile file (cf : https://spring.io/guides/gs/uploading-files)
     */
    @PostMapping
    @Operation(summary = "créer une personne")
    public Person postPerson(@Valid @RequestBody Person person){
        return personService.addPerson(person);
    }

    /**
     * @PathVariable : permet de récupérer en argument une variable de l'URL de la requête HTTP
     * Ne pas oublier d'ajouter dans l'url de mappin comment retrouver cette variable : ici "/{id}"
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "supprimer une personne")
    public void deletePerson(@PathVariable Long id){
        personService.deletePerson(id);
    }

    /**
     * On peut combiner PathVariable et RequestBody
     */
    @PutMapping("/{id}")
    @Operation(summary = "modifier une personne")
    public void postPerson(@PathVariable Long id, @RequestBody Person person){
        person.setId(id);
        personService.savePerson(person);
    }
}
