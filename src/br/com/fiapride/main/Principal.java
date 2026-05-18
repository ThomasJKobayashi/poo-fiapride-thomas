package br.com.fiapride.main;

import br.com.fiapride.model.Passageiro;

public class Principal {

    public static void main(String[] args) {

        // Criando objetos Passageiro
        Passageiro p1 = new Passageiro();
        p1.nome = "Ana Silva";
        p1.cpf = "123.456.789-00";
        p1.saldo = 50.0;
        p1.nota = 5;

        Passageiro p2 = new Passageiro();
        p2.nome = "Carlos Souza";
        p2.cpf = "987.654.321-00";
        p2.saldo = 120.0;
        p2.nota = 4;

        System.out.println("=== FiapRide - Passageiros ===");
        System.out.println("Passageiro 1: " + p1.nome + " | CPF: " + p1.cpf + " | Saldo: R$" + p1.saldo + " | Nota: " + p1.nota);
        System.out.println("Passageiro 2: " + p2.nome + " | CPF: " + p2.cpf + " | Saldo: R$" + p2.saldo + " | Nota: " + p2.nota);
    }
}
