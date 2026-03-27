package com.joaomonteiro.auxiliares;

public class Telefone {
    private String ddd;
    private String numero;
    private String tipo;

    public Telefone(String ddd, String numero, String tipo) {
        this.ddd = ddd;
        this.numero = numero;
        this.tipo = tipo;
    }

    public String getDdd() {
        return ddd;
    }

    public void setDdd(String ddd) {
        this.ddd = ddd;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();

        if (tipo != null && !tipo.isBlank()) {
            builder.append(tipo).append(": ");
        }
        if (ddd != null && !ddd.isBlank()) {
            builder.append("(").append(ddd).append(") ");
        }
        if (numero != null && !numero.isBlank()) {
            builder.append(numero);
        }

        return builder.length() > 0 ? builder.toString() : "Telefone nao informado";
    }
}
