package com.example.maismaes.maismaesanaliseaudio.dto.gemini;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Representa um bloco de conteúdo (partes) enviado ou recebido da API do Gemini.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record GeminiConteudo(
        @JsonProperty("parts")
        List<GeminiParte> partes,

        @JsonProperty("role")
        String papel
) {
    public GeminiConteudo(List<GeminiParte> partes) {
        this(partes, null);
    }
}
