package org.example.types;

public interface IPessoa {
    int getId();
    void setId(int id);

    int getIdade();
    void setIdade(int idade);

    String getNome();
    void setNome(String nome);

    String[] getEnderecos();
    void setEnderecos(String[] enderecos);

    String[] getContatos();
    void setContatos(String[] contatos);

    String[] getDocumentos();
    void setDocumentos(String[] documentos);
}
