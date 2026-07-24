package com.example.flight_booking_system.config;
 
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
 
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
 
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
 
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
 
import org.springframework.security.config.http.SessionCreationPolicy;
 
import org.springframework.security.core.userdetails.UserDetailsService;
 
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
 
import com.example.flight_booking_system.security.JwtAuthenticationFilter;
 
@Configuration
public class SecurityConfig {
 
    private final JwtAuthenticationFilter jwtAuthenticationFilter;
 
    private final UserDetailsService userDetailsService;
 
    private final PasswordConfig passwordConfig;
 
    public SecurityConfig(
            JwtAuthenticationFilter jwtAuthenticationFilter,
            UserDetailsService userDetailsService,
            PasswordConfig passwordConfig) {
 
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        this.userDetailsService = userDetailsService;
        this.passwordConfig = passwordConfig;
    }
 
    @Bean
    public AuthenticationProvider authenticationProvider() {
 
        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider();
 
        provider.setUserDetailsService(userDetailsService);
 
        provider.setPasswordEncoder(
                passwordConfig.passwordEncoder());
 
        return provider;
    }
 
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration)
            throws Exception {
 
        return configuration.getAuthenticationManager();
 
    }
 
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http)
            throws Exception {
 
        http

                .cors(org.springframework.security.config.Customizer.withDefaults())
 
                .csrf(csrf -> csrf.disable())
 
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS))
 
                .authenticationProvider(authenticationProvider())
 
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class)
 
                .authorizeHttpRequests(auth -> auth
 
                        // Public APIs
                        .requestMatchers(
                                "/api/auth/**")
                        .permitAll()

                        //Flight Search and Mapping
                        .requestMatchers(
                                "/api/search/**",
                                "/api/airports/**",
                                "/api/flights/**",
                                "/api/flight-dates/**")
                        .permitAll()

                        .requestMatchers(
                                "/api/bookings/**",
                                "/api/seat-selection/**",
                                "/api/additional-services/**",
                                "/api/tickets/**")
                        .permitAll()
 
                        // Temporary User APIs (remove later if desired)
                        .requestMatchers(
                                "/api/users/**")
                        .permitAll()
 
                        // Admin APIs
                        .requestMatchers(
                                "/api/admin/**")
                        .hasRole("ADMIN")
 
                        // Everything else requires login
                        .anyRequest()
                        .authenticated()
 
                );
 
        return http.build();
 
    }
 
}