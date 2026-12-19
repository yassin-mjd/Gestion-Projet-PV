package org.yassine.interventionservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.yassine.interventionservice.entities.Intervention;

import java.util.List;

public interface InterventionRepository extends JpaRepository<Intervention, Long> {
    List<Intervention> findByChefProjetId(Long chefProjetId);

    @Query("select i from Intervention i where :techId member of i.technicienIds")
    List<Intervention> findByTechnicien(@Param("techId") Long techId);
}
