package fr.eni.demospringdata.bo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreType;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.catalina.User;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
/**
 * @Entity : permet de mapper la classe avec une Table de notre base de donnée
 * Lorsqu'on l'utilise il faut :
 * - spécifier quel est l'attribut identifié comme @Id (clé primaire)
 * - avoir un constructeur sans argument
  */

@Entity
public class Todo {
    @Id
    // startégie IDENTITY : IDENTITY(1,1)en BD
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    /**
     * Bean Validation (standard implementé par Spring Boot Validation)
     * Ajout des contraintes suivantes :
     * - Le nom de ma tâche doit être nom vide (@NotEmpty) et faire entre 5 et 30 caractères @Size(min=5, max=30)
     * - La date de finition de ma tâche doit être dans le futur (@Future)
     */
    @NotEmpty
    @Size(min=5, max=30, message = "le nom de la tâche doit avoir entre 5 et 30 caractères")
    private  String name;

    @Future(message = "une tâche doit être dans le futur")  // message personnalisé
    private LocalDate dueDate;

    /**
     *********** Associations **************
     * Lorsqu'on référence une autre entité dans JPA, on doit préciser quel est le type de relation :
     * - OneToOne
     * - OneToMany
     * - ManyToOne
     * - ManyToMany
     *
     * Ici, dans un diagramme de classe on aurait :
     * responsable : Many (*) to One (1) car on a l'association : Todo  * -- responsable -- 1 Person
     * tache parente : Many (*) to One (1) car on a l'association : Todo  * -- tache parente-- 1 Todo
     * sousTaches : One (1) to Many (*) car on a l'association : Todo  1 --sous-tâches-- * Todo
     * participants : Many (*) to Many (*) car on a l'association : Todo  * -- participent -- * Person
     *
     */




    /**
     * CascadeType.ALL : à utiliser avec précaution
     * Ici on crée / supprime les sous-taches lorsqu'on crée / supprime la tâche principale
     * @JoinColumn : permet d'éviter la table de jointure (on passe plutôt par colonne de jointure)
     */
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "tache_parente_id")
    @Size(max=2, message = "pas plus de 2 sous-tâches")
    private List<Todo> sousTaches = new ArrayList<>();

    @ManyToOne
    // @JsonIgnore : pour éviter une boucle infinie dans l'affichage JSON
    @JsonIgnore
    private Todo tacheParente;

    // @ManyToMany : crée forcement une table de jointure
    @ManyToMany
    private List<Person> participants  = new ArrayList<>();

    @ManyToOne
    /**
     * @JsonManagedReference : pour éviter une boucle infinie dans l'affichage du JSON (car responsable -> taches -> respponsable etc...)
     * Je specifie au JSON Mapper à quel niveau c'est le plus important d'afficher l'information : ici dans le Todo
      */
    @JsonManagedReference
    private Person responsable;
}