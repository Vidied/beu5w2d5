package davidepan.beu5w2d5.entities;

import davidepan.beu5w2d5.enums.StatoViaggio;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "viaggi")
@Getter
@Setter
@NoArgsConstructor
public class Viaggio {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String destinazione;

  @Column(nullable = false)
  private LocalDate data;

  @Column(nullable = false)
  @Enumerated(EnumType.STRING)
  private StatoViaggio statoViaggio;

  public Viaggio(String destinazione, LocalDate data, StatoViaggio statoViaggio) {
    this.destinazione = destinazione;
    this.data = data;
    this.statoViaggio = statoViaggio;
  }
}
