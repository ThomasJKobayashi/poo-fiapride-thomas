package br.com.fiapride.main;

import br.com.fiapride.model.Carro;
import br.com.fiapride.model.Moto;

public class Principal {

    public static void main(String[] args) {

        System.out.println("=== FiapRide - Teste de Heranca ===\n");

        // Carro herda de Veiculo (usa extends e super())
        Carro civic = new Carro("Civic", "BRA-2E19", 50.0, 4);
        civic.abastecer(40.0);
        civic.exibirDados();

        // Moto herda de Veiculo
        Moto cg160 = new Moto("CG 160", "MOT-1A23", 17.0, 160);
        cg160.abastecer(15.0);
        cg160.exibirDados();

        System.out.println("\n--- Carro e Moto herdam metodos de Veiculo ---");
        civic.consumir(5.0);
        cg160.consumir(2.0);

        civic.exibirDados();
        cg160.exibirDados();

        // this.placa = "ABC"; // ERRO: placa eh private na mae, filha nao acessa direto
    }
}
