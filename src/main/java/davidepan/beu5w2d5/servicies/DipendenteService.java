package davidepan.beu5w2d5.servicies;

import davidepan.beu5w2d5.dto.DipendenteDTO;
import davidepan.beu5w2d5.entities.Dipendente;
import davidepan.beu5w2d5.exceptions.BadRequestException;
import davidepan.beu5w2d5.exceptions.ResourceNotFoundException;
import davidepan.beu5w2d5.repositories.DipendenteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DipendenteService {

  private final DipendenteRepository dipendenteRepository;

  public Dipendente save(DipendenteDTO body) {
    //Controllo prima se già esiste un dipendente con la stessa email e username
    if (dipendenteRepository.existsByEmail(body.email())) {
      throw new BadRequestException("Email gia assegnata! " + body.email());
    }

    if (dipendenteRepository.existsByUsername((body.username()))) {
      throw new BadRequestException("Username già assegnato! " + body.username());
    }

    Dipendente nuovoDipendente = new Dipendente(body.username(), body.nome(), body.cognome(), body.email());

    return dipendenteRepository.save(nuovoDipendente);
  }

  public List<Dipendente> findAll() {
    return dipendenteRepository.findAll();
  }

  public Dipendente findById(Long id) {
    return dipendenteRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Dipendende con id: " + id + " non trovato!"));
  }
}