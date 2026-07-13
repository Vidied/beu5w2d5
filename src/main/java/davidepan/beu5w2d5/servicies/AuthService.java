package davidepan.beu5w2d5.servicies;

import davidepan.beu5w2d5.entities.Dipendente;
import davidepan.beu5w2d5.exceptions.UnauthorizedException;
import davidepan.beu5w2d5.dto.LoginDTO;
import davidepan.beu5w2d5.dto.RegisterDTO;
import davidepan.beu5w2d5.repositories.DipendenteRepository;
import davidepan.beu5w2d5.security.JWTTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private DipendenteRepository dipendenteRepository;

    @Autowired
    private JWTTools jwtTools;

    public String authenticateDipendenteAndGenerateToken(LoginDTO payload) {
        Dipendente dipendente = dipendenteRepository.findByEmail(payload.email())
                .orElseThrow(() -> new UnauthorizedException("Credenziali non valide!"));


        if (dipendente.getPassword().equals(payload.password())) {
            return jwtTools.createToken(dipendente);
        } else {
            throw new UnauthorizedException("Credenziali non valide!");
        }
    }


    public Dipendente saveDipendente(RegisterDTO payload) {
        if (dipendenteRepository.existsByEmail(payload.email())) {
            throw new RuntimeException("L'email è già in uso!");
        }

        Dipendente newDipendente = new Dipendente();
        newDipendente.setNome(payload.nome());
        newDipendente.setCognome(payload.cognome());
        newDipendente.setUsername(payload.username());
        newDipendente.setEmail(payload.email());

        newDipendente.setPassword(payload.password());

        return dipendenteRepository.save(newDipendente);
    }
}