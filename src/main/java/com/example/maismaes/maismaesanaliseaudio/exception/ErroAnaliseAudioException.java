package com.example.maismaes.maismaesanaliseaudio.exception;

/**
 * Exceção lançada quando ocorre uma falha na comunicação ou no processamento
 * da resposta da API do Google Gemini.
 */
public class ErroAnaliseAudioException extends RuntimeException {

    public ErroAnaliseAudioException(String message, Throwable cause) {
        super(message, cause);
    }

    public ErroAnaliseAudioException(String message) {
        super(message);
    }
}
