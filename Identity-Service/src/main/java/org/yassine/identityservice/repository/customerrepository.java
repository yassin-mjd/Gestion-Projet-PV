package org.yassine.identityservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.yassine.identityservice.entities.User;

import java.util.Optional;

@RepositoryRestResource
public interface customerrepository extends JpaRepository <User,Long> {
    Optional<User> findFirstByEmailOrTelephoneOrNom(String email, String telephone, String nom);
}
