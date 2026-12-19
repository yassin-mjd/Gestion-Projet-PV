package org.yassine.identityservice.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@DiscriminatorValue("client")
@Getter @Setter @NoArgsConstructor @SuperBuilder
public class Client extends User {
    private String adresse;
}