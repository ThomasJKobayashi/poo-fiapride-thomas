package br.com.fiapride.main;

import br.com.fiapride.model.Veiculo;
import br.com.fiapride.model.Carro;
import br.com.fiapride.model.Moto;

public class Principal {

    public static void main(String[] args) {

        System.out.println("=== FiapRide - Teste de Classes Abstratas ===\n");

        // Veiculo v = new Veiculo("X", "Y", 50.0);
        // ERRO DE COMPILACAO: Cannot instantiate the type Veiculo (eh abstract)

        Carro civic = new Carro("Civic", "BRA-2E19", 50.0, 4);
        civic.abastecer(40.0);

        Moto cg160 = new Moto("CG 160", "MOT-1A23", 17.0, 160);
        cg160.abastecer(15.0);

        // Polimorfismo com classe abstrata
        Veiculo[] frota = { civic, cg160 };

        for (Veiculo v : frota) {
            v.exibirDados();
        }
    }
}
