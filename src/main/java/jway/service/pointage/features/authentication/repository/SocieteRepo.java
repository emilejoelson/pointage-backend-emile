package jway.service.pointage.features.authentication.repository;

import jway.service.pointage.features.authentication.entities.Societe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SocieteRepo extends JpaRepository<Societe, Long> {
}
