package davidepan.beu5w2d5.repositories;

import davidepan.beu5w2d5.entities.Dipendente;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DipendenteRepository extends JpaRepository<Dipendente, Long> {
  boolean existsByEmail(String email);

  boolean existsByUsername(String username);

  Optional<Dipendente> findByEmail(String email);
}