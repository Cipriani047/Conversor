package com.senai.conversor.service;

import com.senai.conversor.dto.RequisicaoDto;
import com.senai.conversor.dto.RespostaDto;
import org.springframework.stereotype.Service;

@Service
public class ConversorService {

    public RespostaDto converter(RequisicaoDto dados) {
        double valorConvertido = 0;
        String tipo = dados.getTipoConversao().toLowerCase();

        if (tipo.equals("cm-m")) {
            valorConvertido = dados.getValor() / 100;
        }
        if (tipo.equals("m-cm")) {
            valorConvertido = dados.getValor() * 100;
        }
        if (tipo.equals("kg-g")) {
            valorConvertido = dados.getValor() * 1000;
        }
        if (tipo.equals("g-kg")) {
            valorConvertido = dados.getValor() / 1000;
        }
        if (tipo.equals("c-f")) {
            valorConvertido = (dados.getValor() * 9 / 5) + 32;
        }
        if (tipo.equals("f-c")) {
            valorConvertido = (dados.getValor() - 32) * 5 / 9;
        }
        return new RespostaDto(dados.getValor(), dados.getTipoConversao(), valorConvertido);
    }
}
