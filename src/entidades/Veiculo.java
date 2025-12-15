package entidades;

public class Veiculo {

    private String marca;
    private String modelo;
    private double valorDiaria;

    public Veiculo(String marca, String modelo, double valorDiaria) {
        this.marca = marca;
        this.modelo = modelo;
        this.valorDiaria = valorDiaria;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public double calcularAluguel(int dias) {
        return valorDiaria * dias;
    }
}
