package davidepan.beu5w2d5.servicies;

import davidepan.beu5w2d5.dto.ViaggioDTO;
import davidepan.beu5w2d5.entities.Viaggio;
import davidepan.beu5w2d5.enums.StatoViaggio;
import davidepan.beu5w2d5.exceptions.ResourceNotFoundException;
import davidepan.beu5w2d5.repositories.ViaggioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ViaggioService {

  private final ViaggioRepository viaggioRepository;

  public Viaggio save(ViaggioDTO body){
    Viaggio nuovoViaggio = new Viaggio(body.destinazione(), body.data(), body.statoViaggio());
    return viaggioRepository.save(nuovoViaggio);
  }

  public List<Viaggio> findAll(){
    return viaggioRepository.findAll();
  }

  public Viaggio findById(Long id){
    return viaggioRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Viaggio con id: " + id + " non è stato trovato!"));
  }

  public Viaggio updateStato(Long id, StatoViaggio nuovoStato){
    Viaggio viaggio = this.findById(id);

    viaggio.setStatoViaggio(nuovoStato);

    return viaggioRepository.save(viaggio);
  }

  public Viaggio findByIdAndUpdate(Long id, ViaggioDTO body) {
    Viaggio trovato = this.findById(id);

    trovato.setDestinazione(body.destinazione());
    trovato.setData(body.data());
    trovato.setStatoViaggio(body.statoViaggio());

    return  viaggioRepository.save(trovato);
  }

  public void findByIdAndDelete(Long id) {
    Viaggio trovato = this.findById(id);
    viaggioRepository.delete(trovato);
  }
}
