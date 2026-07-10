package davidepan.beu5w2d5.repositories;

import davidepan.beu5w2d5.entities.Dipendente;
import davidepan.beu5w2d5.entities.Prenotazione;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface PrenotazioneRepository extends JpaRepository<Prenotazione, Long> {
  boolean existsByDipendenteAndViaggioData(Dipendente dipendente, LocalDate data);
}
