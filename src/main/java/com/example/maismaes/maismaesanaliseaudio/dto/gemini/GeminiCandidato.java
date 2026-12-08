package com.example.maismaes.maismaesanaliseaudio.dto.gemini;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Representa um candidato de resposta retornado pelo Gemini, contendo o
 * conteúdo gerado pelo modelo.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record GeminiCandidato(
        @JsonProperty("content")
        GeminiConteudo conteudo
) {
}
