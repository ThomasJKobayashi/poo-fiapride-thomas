package br.com.fiapride.model;

/**
 * Representa uma viagem no sistema FiapRide.
 * Associacao: Viagem TEM-UM Passageiro e TEM-UM Veiculo.
 */
public class Viagem {

    private Passageiro solicitante;
    private Veiculo veiculo;
    private String origem;
    private String destino;
    private double distanciaKm;
    private double valorCorrida;
    private boolean finalizada;

    private static final double PRECO_POR_KM = 2.50;

    public Viagem(Passageiro solicitante, Veiculo veiculo, String origem, String destino, double distanciaKm) {
        this.solicitante = solicitante;
        this.veiculo = veiculo;
        this.origem = origem;
        this.destino = destino;
        this.distanciaKm = distanciaKm;
        this.valorCorrida = distanciaKm * PRECO_POR_KM;
        this.finalizada = false;
    }

    /**
     * Finaliza a viagem, descontando o saldo do passageiro
     * e consumindo combustivel do veiculo.
     */
    public void finalizar() {
        if (finalizada) {
            System.out.println("Viagem ja foi finalizada.");
            return;
        }

        System.out.println("\n--- Finalizando viagem ---");
        System.out.println("Valor da corrida: R$" + valorCorrida);

        boolean pagou = solicitante.pagar(valorCorrida);
        if (!pagou) {
            System.out.println("Viagem cancelada por falta de saldo.");
            return;
        }

        double consumo = distanciaKm / 10.0; // 10 km/L medio
        veiculo.consumir(consumo);

        this.finalizada = true;
        System.out.println("Viagem finalizada com sucesso!");
    }

    public void exibirResumo() {
        System.out.println("=== Resumo da Viagem ===");
        System.out.println("Passageiro: " + solicitante.getNome());
        System.out.println("Veiculo: " + veiculo.getModelo() + " (" + veiculo.getPlaca() + ")");
        System.out.println("Trajeto: " + origem + " -> " + destino + " (" + distanciaKm + " km)");
        System.out.println("Valor: R$" + valorCorrida);
        System.out.println("Status: " + (finalizada ? "Finalizada" : "Em andamento"));
    }

    // ===== GETTERS =====

    public Passageiro getSolicitante() {
        return solicitante;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public double getValorCorrida() {
        return valorCorrida;
    }

    public boolean isFinalizada() {
        return finalizada;
    }
}
