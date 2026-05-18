package br.com.fiapride.model;

/**
 * Moto - classe filha de Veiculo.
 * Possui atributo especifico: cilindrada.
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

    @Override
    public void exibirDados() {
        System.out.println("[MOTO] Modelo: " + getModelo() + " | Placa: " + getPlaca()
                + " | Cilindrada: " + cilindrada + "cc"
                + " | Combustivel: " + getCombustivel() + "L / " + getCapacidadeTanque() + "L"
                + " | Autonomia: " + calcularAutonomia() + "km");
    }
}
