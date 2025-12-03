package fr.eni.demospringdata.bo;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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
public class Person {
    @Id
    // startégie IDENTITY : IDENTITY(1,1)en BD
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String prenom;
    private String nom;

    @OneToMany
    /**
     * ici par défaut JPA va créer une table de jointure
     * alors que l'info est déja présente dans le colonne responsable_id de Todo
     * La solution pour éviter la redondance, c'est de préciser la colonne de jointure
      */
    @JoinColumn(name = "responsable_id")
    /**
     * @JsonBackReference : pour éviter une boucle infinie dans l'affichage du JSON (car responsable -> taches -> respponsable etc...)
     * Je specifie au JSON Mapper à quel niveau c'est le plus important d'afficher l'information : ici dans le Todo
     */
    @JsonBackReference()
    private List<Todo> listeTaches = new ArrayList<>();

}