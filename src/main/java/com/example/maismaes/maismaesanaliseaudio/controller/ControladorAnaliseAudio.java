package com.example.maismaes.maismaesanaliseaudio.controller;

import com.example.maismaes.maismaesanaliseaudio.dto.RequisicaoAnaliseAudio;
import com.example.maismaes.maismaesanaliseaudio.dto.RespostaAnaliseAudio;
import com.example.maismaes.maismaesanaliseaudio.model.ResultadoAnalise;
import com.example.maismaes.maismaesanaliseaudio.service.ServicoAnaliseAudio;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST responsável por expor o endpoint de análise de áudio.
 * Toda a lógica de negócio é delegada para {@link ServicoAnaliseAudio}.
 */
@RestController
@RequestMapping("/api/analise-audio")
@RequiredArgsConstructor
public class ControladorAnaliseAudio {

    private final ServicoAnaliseAudio servicoAnaliseAudio;

    @PostMapping
    public ResponseEntity<RespostaAnaliseAudio> analisarAudio(@Valid @RequestBody RequisicaoAnaliseAudio requisicao) {
        ResultadoAnalise resultado = servicoAnaliseAudio.analisarAudio(requisicao.audioBase64());
        return ResponseEntity.status(HttpStatus.OK).body(new RespostaAnaliseAudio(resultado));
    }
}
