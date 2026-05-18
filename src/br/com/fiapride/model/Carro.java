package br.com.fiapride.model;

/**
 * Carro - classe filha de Veiculo.
 * Possui atributo especifico: numero de portas.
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

    @Override
    public void exibirDados() {
        System.out.println("[CARRO] Modelo: " + getModelo() + " | Placa: " + getPlaca()
                + " | Portas: " + numeroPortas
                + " | Combustivel: " + getCombustivel() + "L / " + getCapacidadeTanque() + "L"
                + " | Autonomia: " + calcularAutonomia() + "km");
    }
}
