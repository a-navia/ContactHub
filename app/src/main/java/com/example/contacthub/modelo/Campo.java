package com.example.contacthub.modelo;

public class Campo {

    private String etiqueta;
    private String valor;

    public Campo(String etiqueta, String valor) {
        this.etiqueta = etiqueta;
        this.valor = valor;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public String getValor() {
        return valor;
    }
}