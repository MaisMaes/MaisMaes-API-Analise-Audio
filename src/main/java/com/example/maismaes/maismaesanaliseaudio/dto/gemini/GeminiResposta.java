package com.example.maismaes.maismaesanaliseaudio.dto.gemini;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Corpo da resposta retornada pelo endpoint generateContent da API do Gemini.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record GeminiResposta(
        @JsonProperty("candidates")
        List<GeminiCandidato> candidatos
) {
}
