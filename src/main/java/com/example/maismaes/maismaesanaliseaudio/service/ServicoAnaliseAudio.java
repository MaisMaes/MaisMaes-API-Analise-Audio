package com.example.maismaes.maismaesanaliseaudio.service;

import com.example.maismaes.maismaesanaliseaudio.dto.gemini.GeminiCandidato;
import com.example.maismaes.maismaesanaliseaudio.dto.gemini.GeminiConteudo;
import com.example.maismaes.maismaesanaliseaudio.dto.gemini.GeminiDadosInline;
import com.example.maismaes.maismaesanaliseaudio.dto.gemini.GeminiParte;
import com.example.maismaes.maismaesanaliseaudio.dto.gemini.GeminiRequisicao;
import com.example.maismaes.maismaesanaliseaudio.dto.gemini.GeminiResposta;
import com.example.maismaes.maismaesanaliseaudio.exception.ErroAnaliseAudioException;
import com.example.maismaes.maismaesanaliseaudio.model.ResultadoAnalise;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

/**
 * Serviço responsável por enviar o áudio recebido para a API do Google Gemini
 * e interpretar a resposta como uma análise de agressão verbal.
 */
@Slf4j
@Service
public class ServicoAnaliseAudio {

    private static final String MIME_TYPE_AUDIO = "audio/wav";

    private static final String PROMPT_ANALISE = """
            Você é um sistema especializado na identificação de violência verbal contra mulheres.

            Analise o áudio fornecido.

            Determine se existem:
            - insultos
            - ameaças
            - humilhações
            - agressões verbais
            - linguagem ofensiva

            Retorne exclusivamente JSON no formato:

            {
              "agressao": true,
              "severidade": "BAIXA",
              "explicacao": ""
            }

            A severidade deve ser:
            - BAIXA
            - MEDIA
            - ALTA

            Não retorne textos adicionais, markdown ou explicações fora do JSON.
            """;

    private final WebClient geminiWebClient;
    private final ObjectMapper objectMapper;
    private final String apiKey;
    private final String modelo;

    public ServicoAnaliseAudio(WebClient geminiWebClient,
                                ObjectMapper objectMapper,
                                @Value("${gemini.api-key}") String apiKey,
                                @Value("${gemini.model}") String modelo) {
        this.geminiWebClient = geminiWebClient;
        this.objectMapper = objectMapper;
        this.apiKey = apiKey;
        this.modelo = modelo;
    }

    /**
     * Envia o áudio em Base64 para o Gemini e retorna o resultado da análise
     * de agressão verbal.
     *
     * @param audioBase64 áudio codificado em Base64
     * @return resultado da análise de agressão verbal
     */
    public ResultadoAnalise analisarAudio(String audioBase64) {
        GeminiRequisicao requisicao = construirRequisicao(audioBase64);
        GeminiResposta resposta = enviarParaGemini(requisicao);
        String textoResposta = extrairTexto(resposta);
        return converterParaResultado(textoResposta);
    }

    private GeminiRequisicao construirRequisicao(String audioBase64) {
        GeminiParte partePrompt = GeminiParte.deTexto(PROMPT_ANALISE);
        GeminiParte parteAudio = GeminiParte.deAudio(new GeminiDadosInline(MIME_TYPE_AUDIO, audioBase64));

        GeminiConteudo conteudo = new GeminiConteudo(List.of(partePrompt, parteAudio));
        return new GeminiRequisicao(List.of(conteudo));
    }

    private GeminiResposta enviarParaGemini(GeminiRequisicao requisicao) {
        try {
            return geminiWebClient.post()
                    .uri(uriBuilder -> uriBuilder
                            .path("/v1beta/models/{modelo}:generateContent")
                            .queryParam("key", apiKey)
                            .build(modelo))
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(requisicao)
                    .retrieve()
                    .bodyToMono(GeminiResposta.class)
                    .block();
        } catch (WebClientResponseException ex) {
            log.error("Erro ao chamar a API do Gemini. Status: {}, corpo: {}",
                    ex.getStatusCode(), ex.getResponseBodyAsString(), ex);
            throw new ErroAnaliseAudioException(
                    "Falha na comunicação com a API do Gemini: " + ex.getStatusCode(), ex);
        } catch (WebClientRequestException ex) {
            log.error("Erro de requisição ao chamar a API do Gemini", ex);
            throw new ErroAnaliseAudioException("Não foi possível conectar à API do Gemini", ex);
        }
    }

    private String extrairTexto(GeminiResposta resposta) {
        if (resposta == null || resposta.candidatos() == null || resposta.candidatos().isEmpty()) {
            throw new ErroAnaliseAudioException("A API do Gemini não retornou candidatos na resposta");
        }

        GeminiCandidato candidato = resposta.candidatos().get(0);
        if (candidato.conteudo() == null
                || candidato.conteudo().partes() == null
                || candidato.conteudo().partes().isEmpty()) {
            throw new ErroAnaliseAudioException("A API do Gemini retornou um conteúdo vazio");
        }

        return candidato.conteudo().partes().stream()
                .map(GeminiParte::texto)
                .filter(texto -> texto != null && !texto.isBlank())
                .findFirst()
                .orElseThrow(() -> new ErroAnaliseAudioException("A API do Gemini não retornou texto na resposta"));
    }

    private ResultadoAnalise converterParaResultado(String textoResposta) {
        try {
            String jsonLimpo = limparMarkdown(textoResposta);
            return objectMapper.readValue(jsonLimpo, ResultadoAnalise.class);
        } catch (Exception ex) {
            log.error("Erro ao converter a resposta do Gemini em ResultadoAnalise: {}", textoResposta, ex);
            throw new ErroAnaliseAudioException("Não foi possível interpretar a resposta do Gemini", ex);
        }
    }

    private String limparMarkdown(String texto) {
        return texto
                .replaceAll("(?s)```json", "")
                .replaceAll("(?s)```", "")
                .trim();
    }
}
