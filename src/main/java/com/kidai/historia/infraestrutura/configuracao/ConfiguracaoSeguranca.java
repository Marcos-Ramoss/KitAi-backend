package com.kidai.historia.infraestrutura.configuracao;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

/**
 * Configuração de segurança da aplicação
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@Configuration
@EnableWebSecurity
public class ConfiguracaoSeguranca {

    /**
     * Configura a cadeia de filtros de segurança
     * 
     * @param http configuração HTTP
     * @return SecurityFilterChain configurado
     * @throws Exception em caso de erro na configuração
     */
    @Bean
    public SecurityFilterChain cadeiaFiltrosSeguranca(HttpSecurity http) throws Exception {
        http
            // Desabilita CSRF para APIs REST
            .csrf(AbstractHttpConfigurer::disable)
            
            // Configura CORS
            .cors(cors -> cors.configurationSource(fontesConfiguracaoCors()))
            
            // Configura autorização de requisições
            .authorizeHttpRequests(auth -> auth
                // Endpoints públicos (histórias)
                .requestMatchers("/api/historias/**").permitAll()
                
                // Endpoints de saúde e métricas
                .requestMatchers("/actuator/health").permitAll()
                .requestMatchers("/actuator/info").permitAll()
                
                // Documentação da API
                .requestMatchers("/swagger-ui/**").permitAll()
                .requestMatchers("/v3/api-docs/**").permitAll()
                .requestMatchers("/swagger-ui.html").permitAll()
                
                // Recursos estáticos
                .requestMatchers("/favicon.ico").permitAll()
                .requestMatchers("/error").permitAll()
                
                // Endpoints administrativos (futuro)
                .requestMatchers("/api/admin/**").hasRole("ADMIN")
                
                // Endpoints de usuários (futuro)
                .requestMatchers("/api/usuarios/**").hasAnyRole("ADMIN", "USER")
                
                // Todas as outras requisições precisam de autenticação
                .anyRequest().authenticated()
            )
            
            // Configura gerenciamento de sessão como stateless (para APIs REST)
            .sessionManagement(session -> 
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            
            // Configura tratamento de exceções de segurança
            .exceptionHandling(exceptions -> exceptions
                .authenticationEntryPoint((request, response, authException) -> {
                    response.setStatus(401);
                    response.setContentType("application/json");
                    response.getWriter().write("{\"erro\":\"Não autorizado\",\"mensagem\":\"Credenciais inválidas ou ausentes\"}");
                })
                .accessDeniedHandler((request, response, accessDeniedException) -> {
                    response.setStatus(403);
                    response.setContentType("application/json");
                    response.getWriter().write("{\"erro\":\"Acesso negado\",\"mensagem\":\"Permissões insuficientes\"}");
                })
            );

        return http.build();
    }

    /**
     * Configura as fontes de configuração CORS
     * 
     * @return CorsConfigurationSource configurado
     */
    @Bean
    public CorsConfigurationSource fontesConfiguracaoCors() {
        CorsConfiguration configuracao = new CorsConfiguration();
        
        // Configura origens permitidas para desenvolvimento
        configuracao.setAllowedOrigins(Arrays.asList(
            "http://localhost:3000",
            "http://localhost:4200", 
            "http://localhost:8080",
            "http://localhost:8090"
        ));
        
        // Configura métodos HTTP permitidos
        configuracao.setAllowedMethods(Arrays.asList(
            "GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"
        ));
        
        // Configura cabeçalhos permitidos
        configuracao.addAllowedHeader("*");
        
        // Configura se deve permitir credenciais
        configuracao.setAllowCredentials(true);
        
        // Configura cabeçalhos expostos
        configuracao.setExposedHeaders(Arrays.asList(
            "Authorization",
            "Content-Type",
            "X-Total-Count",
            "X-Page-Number",
            "X-Page-Size"
        ));
        
        // Configura tempo de cache para requisições preflight
        configuracao.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource fonte = new UrlBasedCorsConfigurationSource();
        fonte.registerCorsConfiguration("/**", configuracao);
        
        return fonte;
    }
}
