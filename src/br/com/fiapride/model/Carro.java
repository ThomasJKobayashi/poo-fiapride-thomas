package br.com.fiapride.model;

import br.com.fiapride.interfaces.Rastreavel;

/**
 * Carro - extends Veiculo (heranca) + implements Rastreavel (interface).
 * Sobrescreve calcularAutonomia() e implementa metodos da interface.
 */
public class Carro extends Veiculo implements Rastreavel {

    private int numeroPortas;
    private boolean gpsAtivo;

    public Carro(String modelo, String placa, double capacidadeTanque, int numeroPortas) {
        super(modelo, placa, capacidadeTanque);
        this.numeroPortas = numeroPortas;
        this.gpsAtivo = true;
    }

    public int getNumeroPortas() {
        return numeroPortas;
    }

    /**
     * Carro faz 12 km/L em media.
     */
    @Override
    public double calcularAutonomia() {
        return getCombustivel() * 12.0;
    }

    // ===== IMPLEMENTACAO DA INTERFACE RASTREAVEL =====

    @Override
    public String obterLocalizacao() {
        return "[" + PROVEDOR_GPS + "] " + getModelo() + " (" + getPlaca() + ") - Lat:-23.5505, Lng:-46.6333";
    }

    @Override
    public boolean estaAtivo() {
        return gpsAtivo;
    }

    public void setGpsAtivo(boolean gpsAtivo) {
        this.gpsAtivo = gpsAtivo;
    }

    @Override
    public void exibirDados() {
        System.out.println("[CARRO] Modelo: " + getModelo() + " | Placa: " + getPlaca()
                + " | Portas: " + numeroPortas
                + " | Combustivel: " + getCombustivel() + "L / " + getCapacidadeTanque() + "L"
                + " | Autonomia: " + calcularAutonomia() + "km"
                + " | GPS: " + (gpsAtivo ? "Ativo" : "Inativo"));
    }
}
