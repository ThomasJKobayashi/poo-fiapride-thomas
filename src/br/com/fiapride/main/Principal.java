package br.com.fiapride.main;

import br.com.fiapride.interfaces.Rastreavel;
import br.com.fiapride.model.Veiculo;
import br.com.fiapride.model.Carro;
import br.com.fiapride.model.Moto;

public class Principal {

    public static void main(String[] args) {

        System.out.println("=== FiapRide - Teste de Interfaces ===\n");

        Carro civic = new Carro("Civic", "BRA-2E19", 50.0, 4);
        civic.abastecer(40.0);

        Moto cg160 = new Moto("CG 160", "MOT-1A23", 17.0, 160);
        cg160.abastecer(15.0);

        // Polimorfismo com classe abstrata
        Veiculo[] frota = { civic, cg160 };

        System.out.println("--- Dados da frota ---");
        for (Veiculo v : frota) {
            v.exibirDados();
        }

        // Polimorfismo com interface
        Rastreavel[] rastreaveis = { civic, cg160 };

        System.out.println("\n--- Rastreamento GPS ---");
        System.out.println("Provedor: " + Rastreavel.PROVEDOR_GPS);
        for (Rastreavel r : rastreaveis) {
            if (r.estaAtivo()) {
                System.out.println(r.obterLocalizacao());
            } else {
                System.out.println("Veiculo com GPS inativo.");
            }
        }

        // Desativando GPS da moto
        System.out.println("\n--- Desativando GPS da moto ---");
        cg160.setGpsAtivo(false);

        for (Rastreavel r : rastreaveis) {
            if (r.estaAtivo()) {
                System.out.println(r.obterLocalizacao());
            } else {
                System.out.println("Veiculo com GPS inativo.");
            }
        }
    }
}
