package br.com.fiapride.model;

/**
 * Carro - classe filha de Veiculo.
 * Sobrescreve calcularAutonomia() com consumo medio de carro (12 km/L).
 */
public class Carro extends Veiculo {

    private int numeroPortas;

    public Carro(String modelo, String placa, double capacidadeTanque, int numeroPortas) {
        super(modelo, placa, capacidadeTanque);
        this.numeroPortas = numeroPortas;
    }

    public int getNumeroPortas() {
        return numeroPortas;
    }

    /**
     * Sobrescrita: carro faz 12 km/L em media.
     */
    @Override
    public double calcularAutonomia() {
        return getCombustivel() * 12.0;
    }

    @Override
    public void exibirDados() {
        System.out.println("[CARRO] Modelo: " + getModelo() + " | Placa: " + getPlaca()
                + " | Portas: " + numeroPortas
                + " | Combustivel: " + getCombustivel() + "L / " + getCapacidadeTanque() + "L"
                + " | Autonomia: " + calcularAutonomia() + "km");
    }
}
