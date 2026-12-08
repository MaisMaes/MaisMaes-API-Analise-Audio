package com.example.maismaes.maismaesanaliseaudio.dto.gemini;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Dados binários embutidos (inline_data) enviados ao Gemini, contendo
 * o mime type e o conteúdo em Base64.
 */
public record GeminiDadosInline(
        @JsonProperty("mime_type")
        String mimeType,

        @JsonProperty("data")
        String dados
) {
}
