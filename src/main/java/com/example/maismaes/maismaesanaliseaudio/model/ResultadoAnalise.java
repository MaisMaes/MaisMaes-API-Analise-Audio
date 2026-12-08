package com.example.maismaes.maismaesanaliseaudio.model;

/**
 * Representa o resultado da análise de agressão verbal extraído da resposta do Gemini.
 */
public record ResultadoAnalise(
        boolean agressao,
        String severidade,
        String explicacao
) {
}
