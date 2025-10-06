package jway.service.pointage.features.authentication.repository;

import jway.service.pointage.features.authentication.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {

    User findByEmail(String email);

    @Query("SELECT u FROM User u " +
            "LEFT JOIN FETCH u.societes s " +
            "WHERE u.email = :email AND s.societeId = :societeId")
    Optional<User> findByEmailAndSocieteId(@Param("email") String email,
                                           @Param("societeId") Long societeId);
}
