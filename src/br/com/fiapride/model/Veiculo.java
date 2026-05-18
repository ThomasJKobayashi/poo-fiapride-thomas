package br.com.fiapride.model;

/**
 * Classe abstrata que representa um veiculo generico no FiapRide.
 * Nao pode ser instanciada diretamente (new Veiculo() eh impossivel).
 * Filhas DEVEM implementar calcularAutonomia().
 */
public abstract class Veiculo {

    private String modelo;
    private String placa;
    private double combustivel;
    private double capacidadeTanque;

    public Veiculo(String modelo, String placa, double capacidadeTanque) {
        this.modelo = modelo;
        this.placa = placa;
        this.combustivel = 0.0;
        this.capacidadeTanque = capacidadeTanque;
    }

    // ===== GETTERS =====

    public String getModelo() {
        return modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public double getCombustivel() {
        return combustivel;
    }

    public double getCapacidadeTanque() {
        return capacidadeTanque;
    }

    // ===== SETTER PRIVADO =====

    private void setPlaca(String placa) {
        this.placa = placa;
    }

    // ===== METODOS DE NEGOCIO =====

    public void atualizarPlaca(String novaPlaca) {
        if (novaPlaca == null || novaPlaca.length() != 8) {
            System.out.println("Erro: placa invalida. Formato esperado: AAA-0000");
            return;
        }
        System.out.println("Processando troca de placa de " + this.placa + " para " + novaPlaca + "...");
        setPlaca(novaPlaca);
        System.out.println("Placa atualizada com sucesso!");
    }

    public void abastecer(double litros) {
        if (litros <= 0) {
            System.out.println("Erro: quantidade de litros deve ser positiva.");
            return;
        }
        if (this.combustivel + litros > this.capacidadeTanque) {
            double maximo = this.capacidadeTanque - this.combustivel;
            System.out.println("Aviso: tanque comporta apenas mais " + maximo + "L. Abastecimento ajustado.");
            this.combustivel = this.capacidadeTanque;
        } else {
            this.combustivel += litros;
        }
    }

    public void consumir(double litros) {
        if (litros <= 0) return;
        if (litros > this.combustivel) {
            System.out.println("Aviso: combustivel insuficiente. Disponivel: " + this.combustivel + "L");
            return;
        }
        this.combustivel -= litros;
    }

    /**
     * Metodo abstrato - cada filha DEVE implementar com seu proprio consumo.
     * @return autonomia em km com o combustivel atual
     */
    public abstract double calcularAutonomia();

    public void exibirDados() {
        System.out.println("Modelo: " + modelo + " | Placa: " + placa
                + " | Combustivel: " + combustivel + "L / " + capacidadeTanque + "L"
                + " | Autonomia: " + calcularAutonomia() + "km");
    }
}
