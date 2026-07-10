package davidepan.beu5w2d5.controllers;

import davidepan.beu5w2d5.dto.ViaggioDTO;
import davidepan.beu5w2d5.entities.Viaggio;
import davidepan.beu5w2d5.enums.StatoViaggio;
import davidepan.beu5w2d5.servicies.ViaggioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/viaggi")
@RequiredArgsConstructor
public class ViaggioController {

  private final ViaggioService viaggioService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Viaggio save(@RequestBody @Valid ViaggioDTO body) {
    return viaggioService.save(body);
  }

  @GetMapping
  public List<Viaggio> findAll() {
    return viaggioService.findAll();
  }

  @GetMapping("/{id}")
  public Viaggio findById(@PathVariable Long id) {
    return viaggioService.findById(id);
  }

  @PutMapping("/{id}")
  public Viaggio findByIdAndUpdate(@PathVariable Long id, @RequestBody @Valid ViaggioDTO body) {
    return viaggioService.findByIdAndUpdate(id, body);
  }
  
  @PatchMapping("/{id}/stato")
  public Viaggio updateStato(@PathVariable Long id, @RequestParam StatoViaggio nuovoStato) {
    return viaggioService.updateStato(id, nuovoStato);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void findByIdAndDelete(@PathVariable Long id) {
    viaggioService.findByIdAndDelete(id);
  }
}