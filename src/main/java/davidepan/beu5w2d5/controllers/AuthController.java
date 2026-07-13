package davidepan.beu5w2d5.controllers;

import davidepan.beu5w2d5.entities.Dipendente;
import davidepan.beu5w2d5.dto.LoginDTO;
import davidepan.beu5w2d5.dto.RegisterDTO;
import davidepan.beu5w2d5.servicies.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Dipendente register(@RequestBody @Validated RegisterDTO body) {
        return authService.saveDipendente(body);
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody @Validated LoginDTO body) {
        String token = authService.authenticateDipendenteAndGenerateToken(body);
        // Ritorniamo il token racchiuso in un oggetto JSON (es. {"token": "xyz..."})
        return Map.of("token", token);
    }
}