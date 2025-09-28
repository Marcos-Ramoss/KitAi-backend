package com.kidai.historia.infraestrutura.configuracao;

import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.servlet.config.annotation.ContentNegotiationConfigurer;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

/**
 * Configuração Web MVC da aplicação
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@Configuration
public class ConfiguracaoWeb implements WebMvcConfigurer {

    /**
     * Configura os manipuladores de recursos estáticos
     * 
     * @param registry registro de manipuladores de recursos
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Configuração para Swagger UI
        registry.addResourceHandler("/swagger-ui/**")
                .addResourceLocations("classpath:/META-INF/resources/webjars/swagger-ui/")
                .resourceChain(false);

        registry.addResourceHandler("/webjars/**")
                .addResourceLocations("classpath:/META-INF/resources/webjars/")
                .resourceChain(false);

        // Recursos estáticos da aplicação
        registry.addResourceHandler("/static/**")
                .addResourceLocations("classpath:/static/")
                .setCachePeriod(3600)
                .resourceChain(true);

        // Favicon
        registry.addResourceHandler("/favicon.ico")
                .addResourceLocations("classpath:/static/favicon.ico")
                .setCachePeriod(86400)
                .resourceChain(true);
    }

    /**
     * Configura a negociação de conteúdo
     * 
     * @param configurer configurador de negociação de conteúdo
     */
    @Override
    public void configureContentNegotiation(ContentNegotiationConfigurer configurer) {
        configurer
                .favorParameter(false)
                .favorPathExtension(false)
                .ignoreAcceptHeader(false)
                .defaultContentType(org.springframework.http.MediaType.APPLICATION_JSON)
                .mediaType("json", org.springframework.http.MediaType.APPLICATION_JSON)
                .mediaType("xml", org.springframework.http.MediaType.APPLICATION_XML);
    }

    /**
     * Configura os conversores de mensagem HTTP
     * 
     * @param converters lista de conversores
     */
    @Override
    public void configureMessageConverters(List<HttpMessageConverter<?>> converters) {
        // Adiciona conversor JSON personalizado se necessário
        MappingJackson2HttpMessageConverter jsonConverter = new MappingJackson2HttpMessageConverter();
        converters.add(jsonConverter);
    }

    /**
     * Adiciona formatadores personalizados
     * 
     * @param registry registro de formatadores
     */
    @Override
    public void addFormatters(FormatterRegistry registry) {
        // Adicionar formatadores personalizados se necessário
        // Por exemplo, formatadores de data, enum, etc.
    }
}
