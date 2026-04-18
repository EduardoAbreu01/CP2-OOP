package br.com.fiapdelivery.main;

import br.com.fiapdelivery.model.Caminhao;
import br.com.fiapdelivery.model.Moto;
import br.com.fiapdelivery.model.Pacote;
import br.com.fiapdelivery.model.Rota;

public class Main {
    public static void main(String[] args) {
        Caminhao caminhao1 = new Caminhao("ABC-1234",60000.00,8);

        Moto moto1 = new Moto("ADD-3421",80.00,true);

        Pacote pacote1 = new Pacote("SP123","Pendente",12500.00);

        Pacote pacote2 = new Pacote("MG1345","Em Processamento",200.35);

        Rota rota1 = new Rota(pacote1,caminhao1);

        Rota rota2 = new Rota(pacote2,moto1);

        rota1.pacoteEmRota();

        rota2.pacoteEmRota();
    }
}
