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

  //note e preferenzeDefault sono opzionali quindi nullable siccome non tutti i dipendenti hanno bisogno
  //preferenze particolari, le note sono un text per poter indicare qualche preferenza speciale mentre le default sono un enum con
  //delle preferenze standard, ovviamente anche quest'ultime sono nullable in quanto non obbligatori.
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

  public Prenotazione(Dipendente dipendente, Viaggio viaggio, String note, PreferenzeDefault preferenzeDefault) {
    this.note = note;
    this.preferenzeDefault = preferenzeDefault;
    this.dipendente = dipendente;
    this.viaggio = viaggio;
  }
}
