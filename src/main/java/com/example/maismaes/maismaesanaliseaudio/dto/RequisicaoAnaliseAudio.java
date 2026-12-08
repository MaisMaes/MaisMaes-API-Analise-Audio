package com.example.maismaes.maismaesanaliseaudio.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Requisição recebida pela API contendo o áudio codificado em Base64.
 */
public record RequisicaoAnaliseAudio(
        @NotBlank(message = "O campo audioBase64 é obrigatório")
        String audioBase64
) {
}
