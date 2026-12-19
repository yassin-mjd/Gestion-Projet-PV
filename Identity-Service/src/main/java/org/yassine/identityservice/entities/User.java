package org.yassine.identityservice.entities;

import jakarta.persistence.*;
import lombok.*;
import org.yassine.identityservice.role.role;
import lombok.experimental.SuperBuilder;

@NoArgsConstructor @AllArgsConstructor @Getter @Setter @Entity @SuperBuilder
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "dtype", discriminatorType = DiscriminatorType.STRING)
@DiscriminatorValue("User")
@Table(name = "users")
public class User {
    @Id @GeneratedValue
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String password;
    @Enumerated(EnumType.STRING)
    private role role;
}
