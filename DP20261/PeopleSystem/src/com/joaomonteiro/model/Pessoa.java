package com.joaomonteiro.model;

import com.joaomonteiro.auxiliares.Endereco;
import com.joaomonteiro.auxiliares.Telefone;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Pessoa {

    protected String nome;
    protected LocalDate datanasc;
    protected Endereco endereco;
    protected List<Telefone> telefones = new ArrayList<>();

//    public Pessoa(String nome, String datanasc){
//        this.nome = nome;
//        this.datanasc = datanasc;
//    }

    public void cadastrar(){}

    public int obterIdade(){
        return 0;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDatanasc() {
        return datanasc;
    }

    public void setDatanasc(LocalDate datanasc) {
        this.datanasc = datanasc;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public List<Telefone> getTelefones() {
        return telefones;
    }

    public void setTelefones(List<Telefone> telefones) {
        this.telefones = new ArrayList<>(telefones);
    }

    public void adicionarTelefone(Telefone telefone) {
        this.telefones.add(telefone);
    }
}
