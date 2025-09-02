package org.example.types;

public interface IEnderecos {
    int getId();
    void setId(int id);

    String getRua();
    void setRua(String rua);

    String getBairro();
    void setBairro(String bairro);

    String getCidade();
    void setCidade(String cidade);

    String getEstado();
    void setEstado(String estado);

    int getNumero();
    void setNumero(int numero);
}
