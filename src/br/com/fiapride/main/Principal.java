package br.com.fiapride.main;

import br.com.fiapride.model.Veiculo;

public class Principal {

    public static void main(String[] args) {

        Veiculo v1 = new Veiculo(60.0);
        v1.setProprietario("Carlos");
        v1.setPlaca("ABC-1234");

        v1.abastece(50);
        v1.abastece(50);  
        v1.consumir(200);  
        v1.consumir(20);   

        System.out.println(
            "Dono: "           + v1.getProprietario() +
            " | Placa: "       + v1.getPlaca() +
            " | Combustível: " + v1.getCombustivel() + "L" +
            " / "              + v1.getCapacidadeMaxima() + "L"
        );
    }
}
