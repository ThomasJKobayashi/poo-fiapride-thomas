package br.com.fiapride.main;

import br.com.fiapride.model.Passageiro;

public class Principal {

    public static void main(String[] args) {

        Passageiro p1 = new Passageiro();

        System.out.println("=== FiapRide - Teste de Encapsulamento ===");

        // Usando setters com validacao
        p1.setNome("Ana Silva");
        p1.setCpf("123.456.789-00");
        p1.setNota(5);
        p1.adicionarSaldo(150.0);

        p1.exibirDados();

        // Testando validacoes
        System.out.println("\n--- Testes de validacao ---");
        p1.setNome("");           // erro: nome vazio
        p1.setCpf("123");         // erro: CPF invalido
        p1.setNota(10);           // erro: nota fora do range
        p1.adicionarSaldo(-50);   // erro: valor negativo

        // p1.saldo = -100; // ERRO DE COMPILACAO: saldo eh private

        System.out.println("\n--- Dados continuam validos ---");
        p1.exibirDados();
    }
}
