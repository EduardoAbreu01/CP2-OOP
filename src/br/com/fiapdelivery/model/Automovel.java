package br.com.fiapdelivery.model;

public class Automovel {
    private String placa;
    private double capacidadeDeCarga;

    public Automovel(String placa, double capacidadeDeCarga) {
        this.placa = placa;
        this.capacidadeDeCarga = capacidadeDeCarga;
    }

    public String getPlaca() {
        return placa;
    }

    public double getCapacidadeDeCarga() {
        return capacidadeDeCarga;
    }
}
