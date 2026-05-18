package br.com.fiapride.model;

/**
 * Representa um passageiro cadastrado no aplicativo FiapRide.
 */
public class Passageiro {

    String nome;
    String cpf;
    double saldo;
    int nota;

    /**
     * Adiciona saldo na carteira do passageiro.
     * @param valor valor a ser adicionado (deve ser positivo)
     */
    public void adicionarSaldo(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: valor deve ser positivo.");
            return;
        }
        this.saldo += valor;
        System.out.println("Saldo atualizado: R$" + this.saldo);
    }

    /**
     * Desconta o valor da viagem do saldo do passageiro.
     * @param valor custo da viagem
     * @return true se o pagamento foi realizado, false se saldo insuficiente
     */
    public boolean pagar(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: valor da viagem invalido.");
            return false;
        }
        if (this.saldo < valor) {
            System.out.println("Saldo insuficiente. Saldo atual: R$" + this.saldo);
            return false;
        }
        this.saldo -= valor;
        System.out.println("Pagamento de R$" + valor + " realizado. Saldo restante: R$" + this.saldo);
        return true;
    }

    /**
     * Exibe os dados do passageiro formatados.
     */
    public void exibirDados() {
        System.out.println("Nome: " + this.nome + " | CPF: " + this.cpf
                + " | Saldo: R$" + this.saldo + " | Nota: " + this.nota);
    }
}
