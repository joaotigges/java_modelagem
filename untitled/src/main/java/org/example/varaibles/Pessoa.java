package org.example.varaibles;

import org.example.types.IPessoa;



public class Pessoa implements IPessoa{
    private int id;
    private int idade;
    private String nome;
    private Endereco[] enderecos;
    private Contato[] contatos;
    private Documento[] documentos;

    public int getId() {
        return id;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Endereco[] getEnderecos() {
        return enderecos;
    }


    public Contato[] getContatos() {
        return contatos;
    }

    public Documento[] getDocumentos() {
        return documentos;
    }
}

