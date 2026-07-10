package davidepan.beu5w2d5.servicies;

import davidepan.beu5w2d5.dto.DipendenteDTO;
import davidepan.beu5w2d5.dto.PrenotazioneDTO;
import davidepan.beu5w2d5.entities.Dipendente;
import davidepan.beu5w2d5.entities.Prenotazione;
import davidepan.beu5w2d5.entities.Viaggio;
import davidepan.beu5w2d5.exceptions.BadRequestException;
import davidepan.beu5w2d5.exceptions.ResourceNotFoundException;
import davidepan.beu5w2d5.repositories.DipendenteRepository;
import davidepan.beu5w2d5.repositories.PrenotazioneRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PrenotazioneService {

  private final PrenotazioneRepository prenotazioneRepository;
  private final DipendenteService dipendenteService;
  private final ViaggioService viaggioService;

  public Prenotazione save(PrenotazioneDTO body){
    Dipendente dipendente = dipendenteService.findById(body.dipendenteId());

    Viaggio viaggio = viaggioService.findById(body.viaggioId());

    //Controllo booleano per assicurarmi che non sia stata già fatta un'altra prenotazione per la stessa data
    boolean giaPrenotato = prenotazioneRepository.existsByDipendenteAndViaggioData(dipendente, viaggio.getData());
    //Nel caso torni true mandiamo un messaggio di errore
    if(giaPrenotato) {
      throw new BadRequestException("Il dipendente " + dipendente.getNome() + " ha già una prenotazione per la data: " + viaggio.getData());
    }

    Prenotazione nuovaPreno = new Prenotazione(dipendente, viaggio, body.note(), body.preferenzeDefault());

    return  prenotazioneRepository.save(nuovaPreno);
  }

  public List<Prenotazione> findAll(){
    return prenotazioneRepository.findAll();
  }

  public Prenotazione findById(Long id){
    return prenotazioneRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Prenotazione con id: " + id + " non trovata!"));
  }

  public Prenotazione findByIdAndUpdate(Long id, PrenotazioneDTO body) {
    Prenotazione trovata = prenotazioneRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Prenotazione con id: " + id + " non trovata!"));

    Dipendente nuovoDipendente = dipendenteService.findById(body.dipendenteId());
    Viaggio nuovoViaggio = viaggioService.findById(body.viaggioId());

    //Rilancio il controllo per la verifica del giorno già prenotato
    if (!trovata.getViaggio().getId().equals(nuovoViaggio.getId())) {
      boolean giaPrenotato = prenotazioneRepository.existsByDipendenteAndViaggioData(nuovoDipendente, nuovoViaggio.getData());
      if (giaPrenotato) {
        throw new BadRequestException("Il dipendente ha già un impegno per il giorno " + nuovoViaggio.getData());
      }
    }

    //Setto la nuova prenotazione
    trovata.setDipendente(nuovoDipendente);
    trovata.setViaggio(nuovoViaggio);
    trovata.setNote(body.note());
    trovata.setPreferenzeDefault(body.preferenzeDefault());

    return prenotazioneRepository.save(trovata);
  }

  public void findByIdAndDelete(Long id) {
    Prenotazione trovata = prenotazioneRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Prenotazione con id: " + id + " non trovata!"));
    prenotazioneRepository.delete(trovata);
  }
}
