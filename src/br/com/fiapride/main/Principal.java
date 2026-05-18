package br.com.fiapride.main;

import br.com.fiapride.model.Passageiro;

public class Principal {

    public static void main(String[] args) {

        Passageiro p1 = new Passageiro();
        p1.nome = "Ana Silva";
        p1.cpf = "123.456.789-00";
        p1.saldo = 50.0;
        p1.nota = 5;

        System.out.println("=== FiapRide - Teste de Metodos ===");
        p1.exibirDados();

        // Testando adicionarSaldo
        System.out.println("\n--- Adicionando saldo ---");
        p1.adicionarSaldo(100.0);
        p1.adicionarSaldo(-20.0); // deve dar erro

        // Testando pagar
        System.out.println("\n--- Pagando viagem ---");
        p1.pagar(30.0);
        p1.pagar(0);       // valor invalido
        p1.pagar(500.0);   // saldo insuficiente

        System.out.println("\n--- Dados atualizados ---");
        p1.exibirDados();
    }
}
