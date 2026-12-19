package org.yassine.identityservice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.yassine.identityservice.entities.Client;
import org.yassine.identityservice.entities.User;
import org.yassine.identityservice.repository.customerrepository;
import org.yassine.identityservice.role.role;

@SpringBootApplication
public class IdentityServiceApplication {

    public static void main(String[] args) {

        SpringApplication.run(IdentityServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner seed(customerrepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(User.builder()
                        .nom("Admin").prenom("Admin").email("admin@pv.ma").telephone("0600000001")
                        .password(encoder.encode("admin123")).role(role.Admin).build());

                repo.save(User.builder()
                        .nom("Chef").prenom("Chef").email("chef@pv.ma").telephone("0600000002")
                        .password(encoder.encode("chef123")).role(role.ChefProjet).build());

                repo.save(User.builder()
                        .nom("Tech").prenom("Tech").email("tech@pv.ma").telephone("0600000003")
                        .password(encoder.encode("tech123")).role(role.Technician).build());

                repo.save(Client.builder()
                        .nom("med").prenom("med").email("med@gmail.com").telephone("0612345678")
                        .password(encoder.encode("med9957")).role(role.Client).adresse("Casablanca").build());
            }
        };
    }

}
