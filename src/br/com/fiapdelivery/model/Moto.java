package br.com.fiapdelivery.model;

public class Moto extends Automovel{

    private boolean hasBau;

    public Moto(String placa, double capacidadeDeCarga, boolean hasBau) {
        super(placa, capacidadeDeCarga);
        this.hasBau = hasBau;
    }

    public boolean isHasBau() {
        return hasBau;
    }
}
