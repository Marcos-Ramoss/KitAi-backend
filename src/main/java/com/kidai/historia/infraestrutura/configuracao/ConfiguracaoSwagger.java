package com.kidai.historia.infraestrutura.configuracao;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Configuração do Swagger/OpenAPI para documentação da API
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@Configuration
public class ConfiguracaoSwagger {

    @Value("${app.name}")
    private String nomeAplicacao;

    @Value("${app.version}")
    private String versaoAplicacao;

    @Value("${app.description}")
    private String descricaoAplicacao;

    @Value("${server.port}")
    private String portaServidor;

    /**
     * Configura a documentação OpenAPI
     * 
     * @return OpenAPI configurado
     */
    @Bean
    public OpenAPI configurarOpenAPI() {
        return new OpenAPI()
                .info(configurarInformacoes())
                .servers(configurarServidores());
    }

    /**
     * Configura as informações da API
     * 
     @return Info configurado
     */
    private Info configurarInformacoes() {
        return new Info()
                .title(nomeAplicacao + " - API")
                .description(descricaoAplicacao + "\n\n" +
                           "Esta API fornece endpoints para gerenciar histórias infantis educativas, " +
                           "permitindo busca, filtros e visualização de conteúdo apropriado para diferentes faixas etárias.")
                .version(versaoAplicacao)
                .contact(configurarContato())
                .license(configurarLicenca());
    }

    /**
     * Configura informações de contato
     * 
     * @return Contact configurado
     */
    private Contact configurarContato() {
        return new Contact()
                .name("Equipe KidAI")
                .email("contato@kidai.com")
                .url("https://kidai.com");
    }

    /**
     * Configura informações de licença
     * 
     * @return License configurado
     */
    private License configurarLicenca() {
        return new License()
                .name("MIT License")
                .url("https://opensource.org/licenses/MIT");
    }

    /**
     * Configura os servidores disponíveis
     * 
     * @return Lista de servidores configurados
     */
    private List<Server> configurarServidores() {
        Server servidorLocal = new Server()
                .url("http://localhost:" + portaServidor)
                .description("Servidor de Desenvolvimento Local");

        Server servidorDocker = new Server()
                .url("http://localhost:8090")
                .description("Servidor Docker Local");

        return List.of(servidorLocal, servidorDocker);
    }
}
