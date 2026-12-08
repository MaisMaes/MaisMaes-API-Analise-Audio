package com.example.maismaes.maismaesanaliseaudio.dto;

import com.example.maismaes.maismaesanaliseaudio.model.ResultadoAnalise;

/**
 * Resposta devolvida pela API contendo o resultado da análise de agressão verbal.
 */
public record RespostaAnaliseAudio(
        ResultadoAnalise resultado
) {
}
