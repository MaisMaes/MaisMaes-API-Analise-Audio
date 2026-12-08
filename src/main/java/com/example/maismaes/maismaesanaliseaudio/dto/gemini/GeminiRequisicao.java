package com.example.maismaes.maismaesanaliseaudio.dto.gemini;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Corpo da requisição enviada ao endpoint generateContent da API do Gemini.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record GeminiRequisicao(
        @JsonProperty("contents")
        List<GeminiConteudo> conteudos
) {
}
