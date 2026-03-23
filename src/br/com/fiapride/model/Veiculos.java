package br.com.fiapride.model;

public class Veiculo {

    private String proprietario;
    private String placa;
    private double combustivel;
    private double capacidadeMaxima; // Cada veiculo tem um limite maximo

   //Confere capacidade maxima, se não definida -> coloca minimo 
    public Veiculo(double capacidadeMaxima) {
        if (capacidadeMaxima > 0) {
            this.capacidadeMaxima = capacidadeMaxima;
        } else {
            System.out.println("Aviso: capacidade inválida. Usando 50L como padrão minimo.");
            this.capacidadeMaxima = 50.0;
        }
    }

    public void abastece(double litros) {
        if (litros <= 0) {
            System.out.println("Aviso: quantidade de abastecimento inválida.");
            return;
        }
        //quanto é possível colocar
        double espacoDisponivel = capacidadeMaxima - combustivel;
        if (litros > espacoDisponivel) {
            System.out.println("Aviso: tanque comporta apenas " + espacoDisponivel + "L Abastecimento ajustado.");
            combustivel = capacidadeMaxima; // enche o tanque se for acima do possível
        } else {
            combustivel += litros;
        }
    }

    public void consumir(double litros) {
        if (litros <= 0) {
            System.out.println("Aviso: quantidade de consumo inválida.");
            return;
        }
        if (litros > combustivel) {
            System.out.println("Aviso: combustível insuficiente. Disponível: " + combustivel + "L");
            return;
        }
        combustivel -= litros;
    }

    public String getProprietario() { return proprietario; }

    public void setProprietario(String proprietario) {
        if (proprietario != null && !proprietario.isBlank()) {
            this.proprietario = proprietario;
        } else {
            System.out.println("Aviso: nome do proprietário inválido.");
        }
    }

    public String getPlaca() { return placa; }

    public void setPlaca(String placa) {
        if (placa != null && !placa.isBlank()) {
            this.placa = placa;
        } else {
            System.out.println("Aviso: placa inválida.");
        }
    }

    public double getCombustivel() { return combustivel; }

    public double getCapacidadeMaxima() { return capacidadeMaxima; }
}