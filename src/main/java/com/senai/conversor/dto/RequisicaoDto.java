package com.senai.conversor.dto;

public class RequisicaoDto {

    private double valor;
    private String tipoConversao;

    public RequisicaoDto() {
    }

    public RequisicaoDto(double valor, String tipoConvercao) {
        this.valor = valor;
        this.tipoConversao = getTipoConversao();
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getTipoConversao() {
        return tipoConversao;
    }

    public void setTipoConvercao(String tipoConversao) {
        this.tipoConversao = this.tipoConversao;
    }
}
