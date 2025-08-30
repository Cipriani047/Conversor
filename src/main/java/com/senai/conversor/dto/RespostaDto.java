package com.senai.conversor.dto;

public class RespostaDto {

    public double valorOriginal;
    public String tipoConversao;
    public double valorConvertido;

    public RespostaDto() {
    }

    public RespostaDto(double valorOriginal, String tipoConversao, double valorConvertido) {
        this.valorOriginal = valorOriginal;
        this.tipoConversao = tipoConversao;
        this.valorConvertido = valorConvertido;
    }

    public double getValorOriginal() {
        return valorOriginal;
    }

    public void setValorOriginal(double valorOriginal) {
        this.valorOriginal = valorOriginal;
    }

    public String getTipoConversao() {
        return tipoConversao;
    }

    public void setTipoConversao(String tipoConversao) {
        this.tipoConversao = tipoConversao;
    }

    public double getValorConvertido() {
        return valorConvertido;
    }

    public void setValorConvertido(double valorConvertido) {
        this.valorConvertido = valorConvertido;
    }
}
