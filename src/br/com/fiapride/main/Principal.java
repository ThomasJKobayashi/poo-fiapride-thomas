package br.com.fiapride.main;

import br.com.fiapride.model.Passageiro;
import br.com.fiapride.model.Veiculo;
import br.com.fiapride.model.Viagem;

public class Principal {

    public static void main(String[] args) {

        System.out.println("=== FiapRide - Teste de Associacao ===\n");

        // Criando passageiro com saldo
        Passageiro ana = new Passageiro("Ana Silva", "123.456.789-00", 200.0);

        // Criando veiculo abastecido
        Veiculo civic = new Veiculo("Civic", "BRA-2E19", 50.0);
        civic.abastecer(40.0);

        // Criando viagem (associacao: Viagem TEM-UM Passageiro e TEM-UM Veiculo)
        Viagem viagem = new Viagem(ana, civic, "Av. Paulista", "Pinheiros", 8.5);

        viagem.exibirResumo();
        viagem.finalizar();

        System.out.println("\n--- Dados apos viagem ---");
        ana.exibirDados();
        civic.exibirDados();
    }
}
