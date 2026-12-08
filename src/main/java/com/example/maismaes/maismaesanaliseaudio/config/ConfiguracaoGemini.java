package com.example.maismaes.maismaesanaliseaudio.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Configuração do cliente HTTP reativo utilizado para se comunicar com a
 * API do Google Gemini.
 */
@Configuration
public class ConfiguracaoGemini {

    @Bean
    public WebClient geminiWebClient(@Value("${gemini.base-url}") String urlBase) {
        return WebClient.builder()
                .baseUrl(urlBase)
                .build();
    }
}
