package com.meu_app.gerador_contrato.dto;

import com.meu_app.gerador_contrato.model.TipoContrato;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ContratoRequestDTO {

    private TipoContrato tipoContrato;

    private String contratante;
    private String contratado;
    private String servico;
    private String valor;
    private String data;

}