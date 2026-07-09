package husj.referencia.security;

import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtils jwtUtils;

    public JwtAuthenticationFilter(JwtUtils jwtUtils) {
        this.jwtUtils = jwtUtils;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        // Si no hay token → dejar pasar
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            // Extraer token
            String token = authHeader.substring(7);

            // Validar token
            DecodedJWT decodedJWT = jwtUtils.validateToken(token);

            // Obtener roles
            List<GrantedAuthority> authorities = jwtUtils.getAuthorities(decodedJWT);

            // Crear autenticación
            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(
                            decodedJWT.getSubject(),
                            null,
                            authorities
                    );

            // Setear contexto
            SecurityContextHolder.getContext().setAuthentication(authentication);

        } catch (Exception e) {
            // CLAVE: NO lanzar excepción
            // Solo loguear y continuar
            //System.out.println("⚠️ Token inválido: " + e.getMessage());

            // Opcional: limpiar contexto
            SecurityContextHolder.clearContext();
        }

        // Continuar flujo SIEMPRE
        filterChain.doFilter(request, response);
    }
}