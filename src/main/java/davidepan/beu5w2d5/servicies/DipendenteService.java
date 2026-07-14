package davidepan.beu5w2d5.servicies;

import davidepan.beu5w2d5.dto.DipendenteDTO;
import davidepan.beu5w2d5.entities.Dipendente;
import davidepan.beu5w2d5.exceptions.BadRequestException;
import davidepan.beu5w2d5.exceptions.ResourceNotFoundException;
import davidepan.beu5w2d5.repositories.DipendenteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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

  public Page<Dipendente> findAll(int page, int size, String sortBy) {
    Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
    return dipendenteRepository.findAll(pageable);
  }

  public Dipendente findById(Long id) {
    return dipendenteRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Dipendende con id: " + id + " non trovato!"));
  }

  public Dipendente findByIdAndUpdate(Long id, DipendenteDTO body){
    Dipendente trovato = this.findById(id);

    //Controllo per eventuali duplicazioni di email o username come sopra
    if (!trovato.getEmail().equals(body.email()) && dipendenteRepository.existsByEmail(body.email())) {
      throw new BadRequestException("Email gia assegnata! " + body.email());
    }
    if (!trovato.getUsername().equals(body.username()) && dipendenteRepository.existsByUsername(body.username())) {
      throw new BadRequestException("Username già assegnato! " + body.username());
    }

    //Setto i nuovi valori
    trovato.setUsername(body.username());
    trovato.setNome(body.nome());
    trovato.setCognome(body.cognome());
    trovato.setEmail(body.email());

    return dipendenteRepository.save(trovato);
  }

  public void findByIdAndDelete(Long id){
    Dipendente trovato = this.findById(id);
    dipendenteRepository.delete(trovato);
  }
}