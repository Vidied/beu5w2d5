package davidepan.beu5w2d5.controllers;

import davidepan.beu5w2d5.dto.DipendenteDTO;
import davidepan.beu5w2d5.entities.Dipendente;
import davidepan.beu5w2d5.servicies.DipendenteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dipendenti")
@RequiredArgsConstructor
public class DipendenteController {

  private final DipendenteService dipendenteService;

  @GetMapping
  @PreAuthorize("hasAuthority('ADMIN')")
  public Page<Dipendente> getAll(
          @RequestParam(defaultValue = "0") int page,
          @RequestParam(defaultValue = "10") int size,
          @RequestParam(defaultValue = "id") String sortBy
  ) {
    return dipendenteService.findAll(page, size, sortBy);
  }
//nuova sezione per le modifiche personali senza passare l'id nel url
  @GetMapping("/me")
  public Dipendente getOwnProfile(@AuthenticationPrincipal Dipendente authenticatedDipendente) {
    return authenticatedDipendente;
  }

  @PutMapping("/me")
  public Dipendente updateOwnProfile(
          @AuthenticationPrincipal Dipendente authenticatedDipendente,
          @RequestBody @Valid DipendenteDTO body
  ) {
    return dipendenteService.findByIdAndUpdate(authenticatedDipendente.getId(), body);
  }

  @DeleteMapping("/me")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void deleteOwnProfile(@AuthenticationPrincipal Dipendente authenticatedDipendente) {
    dipendenteService.findByIdAndDelete(authenticatedDipendente.getId());
  }

  @PostMapping
  @PreAuthorize("hasAuthority('ADMIN')")
  @ResponseStatus(HttpStatus.CREATED)
  public Dipendente save(@RequestBody @Valid DipendenteDTO body){
    return dipendenteService.save(body);
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAuthority('ADMIN')")
  public Dipendente findById(@PathVariable Long id) {
    return dipendenteService.findById(id);
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasAuthority('ADMIN')")
  public Dipendente findByIdAndUpdate(@PathVariable Long id, @RequestBody @Valid DipendenteDTO body) {
    return dipendenteService.findByIdAndUpdate(id, body);
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasAuthority('ADMIN')")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void findByIdAndDelete(@PathVariable Long id) {
    dipendenteService.findByIdAndDelete(id);
  }

}
