package davidepan.beu5w2d5.entities;

import davidepan.beu5w2d5.enums.PreferenzeDefault;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "prenotazioni", uniqueConstraints = {
    @UniqueConstraint(
        name = "uk_dipendente_data",
        columnNames = {"dipendente_id", "data_viaggio"}
    )
})
@Getter
@Setter
@NoArgsConstructor
public class Prenotazione {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(columnDefinition = "TEXT")
  private String note;

  @Enumerated(EnumType.STRING)
  private PreferenzeDefault preferenzeDefault;

  @ManyToOne
  @JoinColumn(name = "dipendente_id", nullable = false)
  private Dipendente dipendente;

  @ManyToOne
  @JoinColumn(name = "viaggio_id", nullable = false)
  private Viaggio viaggio;

  public Prenotazione(String note, PreferenzeDefault preferenzeDefault, Dipendente dipendente, Viaggio viaggio) {
    this.note = note;
    this.preferenzeDefault = preferenzeDefault;
    this.dipendente = dipendente;
    this.viaggio = viaggio;
  }
}
