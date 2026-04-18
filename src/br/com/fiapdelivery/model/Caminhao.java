package br.com.fiapdelivery.model;

public class Caminhao extends Automovel{

    private int qtdEixos;

    public Caminhao(String placa, double capacidadeDeCarga, int qtdEixos) {
        super(placa, capacidadeDeCarga);
        this.qtdEixos = qtdEixos;
    }

}
