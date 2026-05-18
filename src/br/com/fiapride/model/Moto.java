package br.com.fiapride.model;

/**
 * Moto - classe filha de Veiculo.
 * Sobrescreve calcularAutonomia() com consumo medio de moto (35 km/L).
 */
public class Moto extends Veiculo {

    private int cilindrada;

    public Moto(String modelo, String placa, double capacidadeTanque, int cilindrada) {
        super(modelo, placa, capacidadeTanque);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    /**
     * Sobrescrita: moto faz 35 km/L em media.
     */
    @Override
    public double calcularAutonomia() {
        return getCombustivel() * 35.0;
    }

    @Override
    public void exibirDados() {
        System.out.println("[MOTO] Modelo: " + getModelo() + " | Placa: " + getPlaca()
                + " | Cilindrada: " + cilindrada + "cc"
                + " | Combustivel: " + getCombustivel() + "L / " + getCapacidadeTanque() + "L"
                + " | Autonomia: " + calcularAutonomia() + "km");
    }
}
