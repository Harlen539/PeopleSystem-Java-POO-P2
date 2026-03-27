package com.joaomonteiro.auxiliares;

public class Endereco {

    private String logradouro;      // Rua, Avenida, etc
    private int numero;             // Número do endereço
    private String complemento;     // Apto, bloco, sala (opcional)
    private String bairro;          // Bairro
    private String cidade;          // Cidade
    private String estado;          // Estado (UF)
    private String cep;             // CEP

    public Endereco() {
    }

    public Endereco(String logradouro, int numero, String complemento, String bairro, String cidade, String estado, String cep) {
        this.logradouro = logradouro;
        this.numero = numero;
        this.complemento = complemento;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
    }

    public Endereco(String logradouro, int numero, String cidade) {
        this.logradouro = logradouro;
        this.numero = numero;
        this.cidade = cidade;
    }



    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();

        if (logradouro != null && !logradouro.isBlank()) {
            builder.append(logradouro);
        }
        if (numero > 0) {
            if (builder.length() > 0) {
                builder.append(", ");
            }
            builder.append(numero);
        }
        if (complemento != null && !complemento.isBlank()) {
            if (builder.length() > 0) {
                builder.append(" - ");
            }
            builder.append(complemento);
        }
        if (bairro != null && !bairro.isBlank()) {
            if (builder.length() > 0) {
                builder.append(", ");
            }
            builder.append(bairro);
        }
        if (cidade != null && !cidade.isBlank()) {
            if (builder.length() > 0) {
                builder.append(", ");
            }
            builder.append(cidade);
        }
        if (estado != null && !estado.isBlank()) {
            if (builder.length() > 0) {
                builder.append(" - ");
            }
            builder.append(estado);
        }
        if (cep != null && !cep.isBlank()) {
            if (builder.length() > 0) {
                builder.append(", CEP ");
            }
            builder.append(cep);
        }

        return builder.length() > 0 ? builder.toString() : "Endereco nao informado";
    }
}
