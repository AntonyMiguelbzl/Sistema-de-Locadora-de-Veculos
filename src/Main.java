import entidades.Carro;
import entidades.Moto;
import entidades.Veiculo;

public class Main {
    public static void main(String[] args) {

        Veiculo carro = new Carro("Toyota", "Corolla", 150.0, 4);
        Veiculo moto = new Moto("Honda", "CG 160", 80.0, 160);

        System.out.println("Aluguel do carro: R$ " + carro.calcularAluguel(5));
        System.out.println("Aluguel da moto: R$ " + moto.calcularAluguel(5));
    }
}
