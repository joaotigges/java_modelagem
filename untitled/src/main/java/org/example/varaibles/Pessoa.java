package org.example.varaibles;

import org.example.types.IPessoa;



public class Pessoa implements IPessoa{
    private int id;
    private int idade;
    private String nome;
    private String[] enderecos;
    private String [] Contatos;
    private String [] Documentos;

    public int getIdade() {
        return idade;
    }
    public void setId(int id) {}
    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String[] getEnderecos() {
        return enderecos;
    }

    public void setEnderecos(String[] enderecos) {
        this.enderecos = enderecos;
    }

    public String[] getContatos() {
        return Contatos;
    }

    public void setContatos(String[] contatos) {
        Contatos = contatos;
    }

    public String[] getDocumentos() {
        return Documentos;
    }

    public void setDocumentos(String[] documentos) {
        Documentos = documentos;
    }

    public int getId() {
        return id;
    }


}

