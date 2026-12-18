package com.example.ankaservice.SECURITY;

import com.example.ankaservice.ENTITY.Utilisateur;
import com.example.ankaservice.ENUM.StatutUtilisateur;
import com.example.ankaservice.REPOSITORY.UtilisateurRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import java.util.List;
import org.springframework.stereotype.Component;

import java.io.IOException;


// Filtre chargé de vérifier les Access Tokens JWT
// avant de laisser passer les requêtes vers les ressources protégées.
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter  {

    private final JwtService jwtService;
    private final UtilisateurRepository utilisateurRepository;

    public JwtAuthenticationFilter(
            JwtService jwtService,
            UtilisateurRepository utilisateurRepository
    ) {
        this.jwtService = jwtService;
        this.utilisateurRepository = utilisateurRepository;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String authorizationHeader = request.getHeader("Authorization");

        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }
        String token = authorizationHeader.substring(7);

        if (!jwtService.validerAccessToken(token)) {
            filterChain.doFilter(request, response);
            return;
        }
        String userId = jwtService.getUserIdFromToken(token);

        if (userId == null || userId.isBlank()) {
            filterChain.doFilter(request, response);
            return;
        }

        Long idUtilisateur;

        try {
            idUtilisateur = Long.valueOf(userId);
        } catch (NumberFormatException e) {
            filterChain.doFilter(request, response);
            return;
        }

        Utilisateur utilisateur = utilisateurRepository
                .trouverParIdAvecRoles(idUtilisateur)
                .orElse(null);

        if (utilisateur == null) {
            filterChain.doFilter(request, response);
            return;
        }

        if (utilisateur.getStatutUtilisateur() == StatutUtilisateur.BLOQUE) {
            filterChain.doFilter(request, response);
            return;
        }

        List<SimpleGrantedAuthority> authorities = utilisateur.getRoles()
                .stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getNomRole()))
                .toList();

        if (SecurityContextHolder.getContext().getAuthentication() == null) {

            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(
                            utilisateur.getIdUtilisateur(),
                            null,
                            authorities
                    );

            SecurityContextHolder.getContext().setAuthentication(authentication);
        }
        filterChain.doFilter(request, response);

    }

}