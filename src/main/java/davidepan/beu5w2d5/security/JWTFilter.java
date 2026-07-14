package davidepan.beu5w2d5.security;

import davidepan.beu5w2d5.entities.Dipendente;
import davidepan.beu5w2d5.servicies.DipendenteService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

import static org.aspectj.weaver.tools.cache.SimpleCacheFactory.path;

@Component
public class JWTFilter extends OncePerRequestFilter {

    @Autowired
    private JWTTools jwtTools;

    @Autowired
    private DipendenteService dipendenteService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Per favore inserisci correttamente il token nell'header Authorization");
            return;
        }

        String accessToken = authHeader.replace("Bearer ", "");

        try {
            jwtTools.verifyToken(accessToken);

            String idString = jwtTools.extractIdFromToken(accessToken);
            Long dipendenteId = Long.parseLong(idString);

            Dipendente dipendente = dipendenteService.findById(dipendenteId);

            Authentication authentication = new UsernamePasswordAuthenticationToken(
                    dipendente,
                    null
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);

        } catch (Exception e) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Token non valido o scaduto. Effettua nuovamente il login.");
            return;
        }

        filterChain.doFilter(request, response);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        return new AntPathMatcher().match("/auth/**", request.getServletPath())||
                new AntPathMatcher().match("/dipendenti", path);
    }
}