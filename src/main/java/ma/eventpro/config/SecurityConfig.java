package ma.eventpro.config;

import ma.eventpro.security.RestAccessDeniedHandler;
import ma.eventpro.security.RestAuthenticationEntryPoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http , RestAccessDeniedHandler restAccessDeniedHandler , RestAuthenticationEntryPoint restAuthenticationEntryPoint) throws Exception{
        return http
                .csrf(csrf -> csrf.disable())
                .cors(Customizer.withDefaults())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .httpBasic(basic -> basic.authenticationEntryPoint(restAuthenticationEntryPoint))
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(restAuthenticationEntryPoint)
                        .accessDeniedHandler(restAccessDeniedHandler)
                )
                .authorizeHttpRequests(auth -> auth
                .requestMatchers(HttpMethod.GET ,"/api/events/**").permitAll()
                .requestMatchers("/error").permitAll()
                .requestMatchers(HttpMethod.POST,"/api/events").hasAnyRole("ADMIN","ORGANISATEUR")
                .requestMatchers(HttpMethod.PUT,"/api/events/*/publish").hasAnyRole("ADMIN", "ORGANISATEUR")
                .requestMatchers(HttpMethod.PUT,"/api/events/*/cancel").hasAnyRole("ADMIN", "ORGANISATEUR")
                .requestMatchers(HttpMethod.PATCH,"/api/events/*/cancel").hasAnyRole("ADMIN", "ORGANISATEUR")
                .requestMatchers(HttpMethod.PATCH,"/api/events/*/Modifier").hasAnyRole("ADMIN", "ORGANISATEUR")
                .requestMatchers(HttpMethod.GET, "/api/reservations/*/MyReservations").hasAnyRole("ADMIN", "CLIENT")
                .requestMatchers(HttpMethod.GET, "/api/reservations/*").hasAnyRole("ADMIN", "CLIENT")
                .requestMatchers(HttpMethod.POST, "/api/reservations").hasRole("CLIENT")
                .requestMatchers(HttpMethod.PUT, "/api/reservations/*").hasRole("CLIENT")
                .requestMatchers(HttpMethod.GET,"/api/auth/me").authenticated()
                .requestMatchers("/api/admin/dashboard").hasRole("ADMIN")
                .anyRequest().authenticated())
                .build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource(){
        CorsConfiguration corsConfiguration = new CorsConfiguration();
        corsConfiguration.setAllowedOrigins(List.of("http://localhost:4200"));
        corsConfiguration.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        corsConfiguration.setAllowedHeaders(List.of("*"));
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**",corsConfiguration);
        return source;
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return  new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder){
        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("Admin@123"))
                .roles("ADMIN")
                .build();
        UserDetails organisateur = User.builder()
                .username("organisateur")
                .password(passwordEncoder.encode("Orga@123"))
                .roles("ORGANISATEUR")
                .build();
        UserDetails agent = User.builder()
                .username("agent")
                .password(passwordEncoder.encode("Agent@123"))
                .roles("AGENT_CONTROLE")
                .build();

        UserDetails client = User.builder()
                .username("client")
                .password(passwordEncoder.encode("Client@123"))
                .roles("CLIENT")
                .build();

        return new InMemoryUserDetailsManager(admin,organisateur,agent,client);

    }
}
