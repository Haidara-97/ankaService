package com.example.ankaservice.SECURITY;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import jakarta.servlet.http.HttpServletResponse;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,

            CorsConfigurationSource corsConfigurationSource
    ) throws Exception {

        // Ce code veut faire valoir que toutes les requêtes devront être authentifiées

        http.authorizeHttpRequests(auth -> auth
                .requestMatchers(
                        "/auth/connexion",
                        "/auth/renouvellement",
                        "/api/inscriptions",
                        "/api/inscriptions/verification-telephone",
                        "/api/inscriptions/renvoi-code"
                ).permitAll()
                .requestMatchers(
                        "/api/administrateurs",
                        "/api/administrateurs/**"
                )
                .hasAuthority("ROLE_SUPER_ADMINISTRATEUR")

                .anyRequest().authenticated()
        );

        http.exceptionHandling(exception -> exception
                .authenticationEntryPoint((request, response, authException) ->
                        response.sendError(
                                HttpServletResponse.SC_UNAUTHORIZED,
                                "Authentification requise"
                        )
                )
        );

        http.cors(cors ->
                cors.configurationSource(corsConfigurationSource)
        );

        // Ce code veut faire valoir que Spring Security ne doit pas utiliser
        // une session HTTP classique pour conserver l'état d'authentification entre les requêtes

        http.sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        );

        //Désactive le mécanisme CSRF de Spring Security
        // pour notre API basée sur les tokens transmis explicitement.

        http.csrf(AbstractHttpConfigurer::disable);

        http.addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
        );


        return http.build();


    }

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }


}
