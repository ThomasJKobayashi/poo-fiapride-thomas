package br.com.fiapride.model;

import br.com.fiapride.interfaces.Rastreavel;

/**
 * Moto - extends Veiculo (heranca) + implements Rastreavel (interface).
 * Sobrescreve calcularAutonomia() e implementa metodos da interface.
 */
public class Moto extends Veiculo implements Rastreavel {

    private int cilindrada;
    private boolean gpsAtivo;

    public Moto(String modelo, String placa, double capacidadeTanque, int cilindrada) {
        super(modelo, placa, capacidadeTanque);
        this.cilindrada = cilindrada;
        this.gpsAtivo = true;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    /**
     * Moto faz 35 km/L em media.
     */
    @Override
    public double calcularAutonomia() {
        return getCombustivel() * 35.0;
    }

    // ===== IMPLEMENTACAO DA INTERFACE RASTREAVEL =====

    @Override
    public String obterLocalizacao() {
        return "[" + PROVEDOR_GPS + "] " + getModelo() + " (" + getPlaca() + ") - Lat:-23.5489, Lng:-46.6388";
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
        System.out.println("[MOTO] Modelo: " + getModelo() + " | Placa: " + getPlaca()
                + " | Cilindrada: " + cilindrada + "cc"
                + " | Combustivel: " + getCombustivel() + "L / " + getCapacidadeTanque() + "L"
                + " | Autonomia: " + calcularAutonomia() + "km"
                + " | GPS: " + (gpsAtivo ? "Ativo" : "Inativo"));
    }
}
