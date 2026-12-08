package com.example.maismaes.maismaesanaliseaudio.dto.gemini;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Representa uma parte do conteúdo enviado ao Gemini: pode conter texto
 * ou dados binários embutidos (inline_data), como o áudio em Base64.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record GeminiParte(
        @JsonProperty("text")
        String texto,

        @JsonProperty("inline_data")
        GeminiDadosInline dadosInline
) {

    public static GeminiParte deTexto(String texto) {
        return new GeminiParte(texto, null);
    }

    public static GeminiParte deAudio(GeminiDadosInline dadosInline) {
        return new GeminiParte(null, dadosInline);
    }
}
