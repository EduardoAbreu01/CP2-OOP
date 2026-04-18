package br.com.fiapdelivery.model;

public class Rota {

    private Pacote pacote;
    private Automovel automovel;

    public Rota(Pacote pacote, Automovel automovel) {
        this.pacote = pacote;
        this.automovel = automovel;
    }

    public void pacoteEmRota(){
        System.out.println("Levando pacote " + pacote.getCodigoDePostagem() + " no veiculo " + automovel.getPlaca());
    }

}
