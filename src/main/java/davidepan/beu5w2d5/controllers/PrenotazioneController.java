package davidepan.beu5w2d5.controllers;

import davidepan.beu5w2d5.dto.PrenotazioneDTO;
import davidepan.beu5w2d5.entities.Prenotazione;
import davidepan.beu5w2d5.servicies.PrenotazioneService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prenotazioni")
@RequiredArgsConstructor
public class PrenotazioneController {

  private final PrenotazioneService prenotazioneService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Prenotazione save(@RequestBody @Valid PrenotazioneDTO body) {
    return prenotazioneService.save(body);
  }

  @GetMapping
  public List<Prenotazione> findAll() {
    return prenotazioneService.findAll();
  }

  @GetMapping("/{id}")
  public Prenotazione findById(@PathVariable Long id) {
    return prenotazioneService.findById(id);
  }

  @PutMapping("/{id}")
  public Prenotazione findByIdAndUpdate(@PathVariable Long id, @RequestBody @Valid PrenotazioneDTO body) {
    return prenotazioneService.findByIdAndUpdate(id, body);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void findByIdAndDelete(@PathVariable Long id) {
    prenotazioneService.findByIdAndDelete(id);
  }
}