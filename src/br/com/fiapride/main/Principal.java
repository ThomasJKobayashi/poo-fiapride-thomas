package br.com.fiapride.main;

import br.com.fiapride.model.Passageiro;
import br.com.fiapride.model.Veiculo;

public class Principal {

    public static void main(String[] args) {

        System.out.println("=== FiapRide - Teste de Construtores ===\n");

        // Construtor padrao (usa this() internamente)
        Passageiro p1 = new Passageiro();
        p1.exibirDados();

        // Construtor com nome e CPF
        Passageiro p2 = new Passageiro("Ana Silva", "123.456.789-00");
        p2.exibirDados();

        // Construtor completo
        Passageiro p3 = new Passageiro("Carlos Souza", "987.654.321-00", 200.0);
        p3.exibirDados();

        System.out.println("\n--- Veiculos ---");

        Veiculo v1 = new Veiculo("Civic", "BRA-2E19", 50.0);
        v1.abastecer(40.0);
        v1.exibirDados();

        // Testando atualizarPlaca (usa setPlaca private internamente)
        System.out.println("\n--- Troca de placa ---");
        v1.atualizarPlaca("XYZ-9A88");
        v1.exibirDados();

        // v1.setPlaca("HACK"); // ERRO: setPlaca eh private
    }
}
