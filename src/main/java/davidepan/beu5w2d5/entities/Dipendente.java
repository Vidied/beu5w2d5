package davidepan.beu5w2d5.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "dipendenti")
@Getter
@Setter
@NoArgsConstructor
public class Dipendente {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true)
  private String username;

  @Column(nullable = false)
  private String nome;

  @Column(nullable = false)
  private String cognome;

  @Column(nullable = false, unique = true)
  private String email;

  @Column(nullable = false)
  private String password;

//Per le immagini del profilo se mai riuscirò a implementarlo in tempo
//  private String imgProfiloUrl;


  public Dipendente(String username, String nome, String cognome, String email) {
    this.username = username;
    this.email = email;
    this.cognome = cognome;
    this.nome = nome;
  }
}
