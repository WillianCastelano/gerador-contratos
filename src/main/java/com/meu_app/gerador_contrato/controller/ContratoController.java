package com.meu_app.gerador_contrato.controller;

import com.meu_app.gerador_contrato.dto.ContratoRequestDTO;
import com.meu_app.gerador_contrato.services.ContratoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@CrossOrigin("*")
@RestController
@RequestMapping("/contratos")
@RequiredArgsConstructor
public class ContratoController {

    private final ContratoService service;

    @PostMapping("/gerar")
    public ResponseEntity<byte[]> gerar(@RequestBody ContratoRequestDTO dto) {

        byte[] pdf = service.gerarContrato(dto);

        return ResponseEntity.ok()
                .header("Content-Type", "application/pdf")
                .header("Content-Disposition", "attachment; filename=contrato.pdf")
                .body(pdf);
    }
}