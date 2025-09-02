package org.example.types;

import org.example.varaibles.Contato;
import org.example.varaibles.Documento;
import org.example.varaibles.Endereco;

public interface IPessoa {
    int getId();

    int getIdade();
    void setIdade(int idade);

    String getNome();
    void setNome(String nome);

    Endereco[] getEnderecos();

    Contato[] getContatos();

    Documento[] getDocumentos();
}
