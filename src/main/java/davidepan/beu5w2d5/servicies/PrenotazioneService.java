package davidepan.beu5w2d5.servicies;

import davidepan.beu5w2d5.dto.DipendenteDTO;
import davidepan.beu5w2d5.dto.PrenotazioneDTO;
import davidepan.beu5w2d5.entities.Dipendente;
import davidepan.beu5w2d5.entities.Prenotazione;
import davidepan.beu5w2d5.entities.Viaggio;
import davidepan.beu5w2d5.exceptions.BadRequestException;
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
      throw new BadRequestException("Il dipendente " + dipendente.getNome() + "ha già una prenotazione per la data: " + viaggio.getData());
    }

    Prenotazione nuovaPreno = new Prenotazione(dipendente, viaggio, body.note(), body.preferenzeDefault());

    return  prenotazioneRepository.save(nuovaPreno);
  }

  public List<Prenotazione> findAll(){
    return prenotazioneRepository.findAll();
  }
}
