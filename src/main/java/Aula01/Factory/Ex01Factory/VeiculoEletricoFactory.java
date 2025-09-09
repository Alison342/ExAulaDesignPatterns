package Aula01.Factory.Ex01Factory;

public class VeiculoEletricoFactory {
    public static VeiculoEletrico createNewVeiculoEletrico(String tipoVeiculo) {
        return switch (tipoVeiculo) {
            case "carro" -> new CarroEletrico();
            case "moto" -> new MotoEletrica();
            case "patinete" -> new PatineteEletrico();
            default -> throw new IllegalArgumentException("Tipo Inválido");
        };
    }
}
