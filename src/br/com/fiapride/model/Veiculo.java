package br.com.fiapride.model;

/**
 * Representa um veiculo cadastrado no sistema FiapRide.
 * Modelo eh imutavel (nao possui setter).
 * Placa so pode ser alterada via metodo de negocio atualizarPlaca().
 */
public class Veiculo {

    private String modelo;
    private String placa;
    private double combustivel;
    private double capacidadeTanque;

    /**
     * Construtor padrao.
     */
    public Veiculo() {
        this("Modelo generico", "AAA-0000", 50.0);
    }

    /**
     * Construtor customizado.
     */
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

    // NAO existe setModelo() - modelo eh imutavel apos criacao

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

    /**
     * Setter privado - so pode ser acessado internamente via atualizarPlaca().
     */
    private void setPlaca(String placa) {
        this.placa = placa;
    }

    // ===== METODOS DE NEGOCIO =====

    /**
     * Metodo publico que encapsula a logica de troca de placa.
     * Simula um processo real (ex: validacao no Detran).
     */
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
        System.out.println("Combustivel atual: " + this.combustivel + "L / " + this.capacidadeTanque + "L");
    }

    public void consumir(double litros) {
        if (litros <= 0) {
            return;
        }
        if (litros > this.combustivel) {
            System.out.println("Aviso: combustivel insuficiente. Disponivel: " + this.combustivel + "L");
            return;
        }
        this.combustivel -= litros;
    }

    public void exibirDados() {
        System.out.println("Modelo: " + modelo + " | Placa: " + placa
                + " | Combustivel: " + combustivel + "L / " + capacidadeTanque + "L");
    }
}
