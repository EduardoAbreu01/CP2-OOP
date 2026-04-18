package br.com.fiapdelivery.model;

public class Pacote {

    private String codigoDePostagem;
    private double preco;
    private String statusDaEntrega;

    public Pacote(String codigoDePostagem, String statusDaEntrega, double preco) {
        this.codigoDePostagem = codigoDePostagem;
        this.statusDaEntrega = statusDaEntrega;
        this.preco = preco;
    }

    public void alteraStatus(String statusAtualizado){
        statusDaEntrega = statusAtualizado;
    }

    public String getCodigoDePostagem() {
        return codigoDePostagem;
    }


}
