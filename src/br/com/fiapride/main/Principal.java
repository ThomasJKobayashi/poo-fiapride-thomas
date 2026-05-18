package br.com.fiapride.main;

import br.com.fiapride.model.Veiculo;
import br.com.fiapride.model.Carro;
import br.com.fiapride.model.Moto;

public class Principal {

    public static void main(String[] args) {

        System.out.println("=== FiapRide - Teste de Polimorfismo ===\n");

        // Criando frota com tipos diferentes
        Carro civic = new Carro("Civic", "BRA-2E19", 50.0, 4);
        civic.abastecer(40.0);

        Carro onix = new Carro("Onix", "ABC-1D23", 44.0, 4);
        onix.abastecer(30.0);

        Moto cg160 = new Moto("CG 160", "MOT-1A23", 17.0, 160);
        cg160.abastecer(15.0);

        Moto pcx = new Moto("PCX 150", "MOT-9B77", 8.0, 150);
        pcx.abastecer(8.0);

        // Array de Veiculo (tipo generico) - polimorfismo em acao
        Veiculo[] frota = { civic, onix, cg160, pcx };

        System.out.println("--- Frota FiapRide ---");
        for (Veiculo veiculo : frota) {
            // O Java chama o calcularAutonomia() correto de cada subclasse
            veiculo.exibirDados();
        }

        System.out.println("\n--- Autonomia individual ---");
        for (Veiculo veiculo : frota) {
            System.out.println(veiculo.getModelo() + " -> Autonomia: " + veiculo.calcularAutonomia() + "km");
        }
    }
}
