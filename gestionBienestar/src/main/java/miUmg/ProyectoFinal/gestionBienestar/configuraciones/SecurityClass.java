package miUmg.ProyectoFinal.gestionBienestar.configuraciones;

import lombok.RequiredArgsConstructor;
import miUmg.ProyectoFinal.gestionBienestar.seguridad.jwt.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration // Anotacion que nos permite configurar parametros del proyecto
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityClass {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final AuthenticationProvider authProvider;

    @Bean // anotacion para que esta clase sea inyectada de manera automatica
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception { // Este metodo es el que va a gestionar todas
        // las configuraciones de seguridad de la aplicacion y va a devolver todas las restricciones. (Una cadena de filtro)

        return http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(authRequest ->
                        authRequest
                                .requestMatchers("/error").permitAll()
                                .requestMatchers("/auth/**").permitAll()
                                .requestMatchers("/api/admin**").hasRole("ADMIN")
                                .requestMatchers("/api/me**").hasRole("CLIENTE")
                                .anyRequest().authenticated()
                ).sessionManagement( sessionManager ->
                        sessionManager
                                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authenticationProvider(authProvider)
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint((request, response, authException) -> {
                            response.setStatus(HttpStatus.FORBIDDEN.value());
                            response.setContentType("application/json");
                            response.getWriter().write(
                                    "{\"message\":\"" + "Necesitas tener un token de inicio de sesion valido" + "\",\"status\":403}"
                            );
                        }))
                .build();
    }
}

