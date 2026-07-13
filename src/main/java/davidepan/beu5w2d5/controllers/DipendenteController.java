package davidepan.beu5w2d5.controllers;

import davidepan.beu5w2d5.dto.DipendenteDTO;
import davidepan.beu5w2d5.entities.Dipendente;
import davidepan.beu5w2d5.servicies.DipendenteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dipendenti")
@RequiredArgsConstructor
public class DipendenteController {

  private final DipendenteService dipendenteService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Dipendente save(@RequestBody @Valid DipendenteDTO body){
    return dipendenteService.save(body);
  }

  @GetMapping("/{id}")
  public Dipendente findById(@PathVariable Long id) {
    return dipendenteService.findById(id);
  }

  @PutMapping("/{id}")
  public Dipendente findByIdAndUpdate(@PathVariable Long id, @RequestBody @Valid DipendenteDTO body) {
    return dipendenteService.findByIdAndUpdate(id, body);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void findByIdAndDelete(@PathVariable Long id) {
    dipendenteService.findByIdAndDelete(id);
  }

  @GetMapping
  public List<Dipendente> getAll() {
    return dipendenteService.findAll();
  }
}
