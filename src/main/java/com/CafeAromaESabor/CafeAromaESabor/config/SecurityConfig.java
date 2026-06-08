package com.CafeAromaESabor.CafeAromaESabor.config; // Ajuste para o pacote do seu projeto

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        // Permite acesso público aos arquivos estáticos, login e console H2
                        .requestMatchers("/css/**", "/images/**", "/js/**", "/login", "/h2-console/**").permitAll()
                        // Qualquer outra requisição precisa estar autenticada
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        // Define a página de login (template `login.html` em /login)
                        .loginPage("/login")
                        // A URL onde o Spring Security vai processar o POST do formulário
                        .loginProcessingUrl("/login")
                        // Redireciona para a raiz (index) após login
                        .defaultSuccessUrl("/", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                )
                // libera o uso de frames para o console H2
                .headers(headers -> headers.frameOptions().sameOrigin())
                // desabilita CSRF para simplificar (aceitável em ambiente de desenvolvimento)
                .csrf(csrf -> csrf.disable());

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        // Criação de usuários em memória para teste
        UserDetails admin = User.builder()
                .username("gerente")
                .password(passwordEncoder.encode("1234"))
                .roles("ADMIN")
                .build();

        UserDetails funcionario = User.builder()
                .username("atendente")
                .password(passwordEncoder.encode("12345"))
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(admin, funcionario);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // O Spring Security 6 exige um codificador de senhas por segurança
        return new BCryptPasswordEncoder();
    }
}